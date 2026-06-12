package rkt.org.railwayapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rkt.org.railwayapp.Entity.Seat;
import rkt.org.railwayapp.Entity.Train;
import rkt.org.railwayapp.Exception.TrainNotFoundException;
import rkt.org.railwayapp.Repository.SeatRepository;
import rkt.org.railwayapp.Repository.TrainRepository;

import java.util.Collections;
import java.util.List;

@Service
public class SeatService {
    @Autowired
    private SeatRepository seatRepository;
    @Autowired
    private TrainRepository trainRepository;

    public Seat addSeat(Seat seat){
        Train existingtrain = trainRepository.findById(seat.getTrain().getId())
                .orElseThrow(()-> new TrainNotFoundException("Train not found"));

        if(seatRepository.existsBySeatNumberAndCoach_CoachNumberAndTrain(seat.getSeatNumber(),
                seat.getCoach().getCoachNumber(),
                existingtrain)){
            throw new RuntimeException("Seat already exists");
        }
        seat.setTrain(existingtrain);
        return seatRepository.save(seat);
    }
    public Seat updateSeat(Seat updateSeat , Long id){
        Seat seat = seatRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Seat Not Found"));

        seat.setSeatNumber(updateSeat.getSeatNumber());
        seat.setBerthType(updateSeat.getBerthType());
        return seatRepository.save(seat);
    }

    public Seat findById(Long id){
        return seatRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Seat Not Found"));
    }
    public List<Seat> findAllSeats() {
        return seatRepository.findAll();
    }
    public List<Seat> getAvailableSeats(Long trainId){
        return seatRepository.findByTrainIdAndStatus(trainId,"AVAILABLE");

    }

}
