package rkt.org.railwayapp.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.railwayapp.Dto.BookingRequest;
import rkt.org.railwayapp.Dto.BookingResponseDto;
import rkt.org.railwayapp.Entity.Booking;
import rkt.org.railwayapp.Service.BookingService;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @PostMapping
    public ResponseEntity<BookingResponseDto> createBooking(@RequestBody BookingRequest bookingRequest){
        return new ResponseEntity<>(bookingService.createBooking(bookingRequest), HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id){
        return new ResponseEntity<>(bookingService.cancelBooking(id),HttpStatus.OK);
    }
    @GetMapping("/{bookingNumber}")
    public ResponseEntity<Booking> getbyBookingNumber(@PathVariable String bookingNumber){
        return new ResponseEntity<>(bookingService.getbyBookingNumber(bookingNumber),HttpStatus.OK);
    }
}
