package rkt.org.railwayapp.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import rkt.org.railwayapp.Dto.BookingRequest;
import rkt.org.railwayapp.Dto.BookingResponseDto;
import rkt.org.railwayapp.Dto.SeatResponse;
import rkt.org.railwayapp.Entity.*;
import rkt.org.railwayapp.Exception.TrainNotFoundException;
import rkt.org.railwayapp.Repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    private final UserRepository userRepository;
    private final  TrainRepository trainRepository;
    private final RouteRepository routeRepository;
    private final SeatRepository seatRepository;
    private final StationRepository stationRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public BookingService(UserRepository userRepository, TrainRepository trainRepository, RouteRepository routeRepository, SeatRepository seatRepository, StationRepository stationRepository, BookingRepository bookingRepository, PaymentRepository paymentRepository) {
        this.userRepository = userRepository;
        this.trainRepository = trainRepository;
        this.routeRepository = routeRepository;
        this.seatRepository = seatRepository;
        this.stationRepository = stationRepository;
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
    }
    @Transactional
    public BookingResponseDto createBooking(BookingRequest bookingRequest){
        Train train = trainRepository.findById(bookingRequest.getTrainId())
                .orElseThrow(()->new TrainNotFoundException("Train Not Found"));
        User user = userRepository.findById(bookingRequest.getUserId())
                .orElseThrow(()->new RuntimeException("User not found"));
        Station sourceStation = stationRepository.findById(bookingRequest.getSourceStationId())
                .orElseThrow(()->new RuntimeException("Source Station Not Found"));
        Station destinationStation = stationRepository.findById(bookingRequest.getDestinationStationId())
                .orElseThrow(()->new RuntimeException("Destination Station Not Found"));
        Route sourceRoute = routeRepository.findByTrainAndStation(train,sourceStation)
                .orElseThrow(()-> new RuntimeException("Invalid Source Route"));
        Route destinationRoute = routeRepository.findByTrainAndStation(train,destinationStation)
                .orElseThrow(()-> new RuntimeException("Invalid Destination Route"));

        if(sourceRoute.getStopNumber()>=destinationRoute.getStopNumber()){
            throw new RuntimeException("Invalid Journey Route");
        }
        List<Seat> selectedSeats = seatRepository.findAllById(bookingRequest.getSeatIds());
        if(selectedSeats.isEmpty()){
            throw new RuntimeException("No Seats Selected");
        }
        for(Seat seats : selectedSeats) {
            if (!"AVAILABLE".equals(seats.getStatus())) {
                throw new RuntimeException("Seat Already Booked ");
            }

        }
        Double totalFare = selectedSeats.stream()
                .mapToDouble(Seat::getTotalFare)
                .sum();


        Booking booking = new Booking();
        booking.setUser(user);
        booking.setTrain(train);
        booking.setJournalDate(LocalDate.now());
        booking.setBookingStatus("CONFIRMED");
        booking.setBookingNumber(UUID.randomUUID().toString());
        booking.setBookingDateTime(LocalDateTime.now());
        Booking saveBooking = bookingRepository.save(booking);

        Payment payment = new Payment();
        payment.setPaymentAmount(totalFare);
        payment.setPaymentMethod(bookingRequest.getPaymentMethod());
        payment.setPaymentStatus("SUCCESS");
        payment.setPaymentDateTime(LocalDateTime.now());
        payment.setTransactionId(UUID.randomUUID().toString());
        Payment savedPayment = paymentRepository.save(payment);
        saveBooking.setPayment(savedPayment);

        selectedSeats.forEach(seat -> {
            seat.setStatus("BOOKED");
            seat.setBooking(saveBooking);
        });
        seatRepository.saveAll(selectedSeats);
        return mapToDto(saveBooking , selectedSeats);
    }
   public Booking getbyBookingNumber(String bookingNumber){
         return bookingRepository.findByBookingNumber(bookingNumber)
                 .orElseThrow(()->new RuntimeException("Booking not found with "+ bookingNumber));

   }
    @Transactional
    public Booking cancelBooking(Long id){
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Booking not found with "+id ));

        if("CANCELLED".equals(booking.getBookingStatus())){
            throw new RuntimeException("Booking Already Cancelled");
        }
        booking.setBookingStatus("CANCELLED");

        List<Seat> selectedSeats = seatRepository.findByBooking(booking);

        selectedSeats.forEach(seat -> {
            seat.setStatus("AVAILABLE");
            seat.setBooking(null);
        });
        if(booking.getPayment() != null){
            booking.getPayment().setPaymentStatus("REFUNDED");
        }
        Booking updatedBooking = bookingRepository.save(booking);

        return updatedBooking;
    }
  private BookingResponseDto mapToDto(Booking booking, List<Seat> seats){
        BookingResponseDto bookingResponseDto = new BookingResponseDto();
        bookingResponseDto.setBookingDateTime(booking.getBookingDateTime());
        bookingResponseDto.setBookingNumber(booking.getBookingNumber());
        bookingResponseDto.setBookingStatus(booking.getBookingStatus());
        bookingResponseDto.setTrainNumber(booking.getTrain().getTrainNumber());
        bookingResponseDto.setUsername(booking.getUser().getUsername());
        bookingResponseDto.setResponses(seats.stream()
                .map(seat -> {
                    SeatResponse s = new SeatResponse();
                    s.setBerthType(seat.getBerthType());
                    s.setSeatNumber(seat.getSeatNumber());
                    s.setTotalFare(seat.getTotalFare());
                    s.setSeatId(seat.getId());
                    return s;
                }) .toList()
        );

      return bookingResponseDto;
  }

}
