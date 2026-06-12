package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.railwayapp.Entity.Booking;
import rkt.org.railwayapp.Entity.Seat;
import rkt.org.railwayapp.Entity.Train;

import java.util.List;
import java.util.Optional;

public interface SeatRepository extends JpaRepository<Seat,Long> {
    boolean existsBySeatNumberAndCoach_CoachNumberAndTrain(Integer seatNumber , String coachNumber , Train train);
    List<Seat> findByTrainIdAndStatus(Long train_id , String status);


    List<Seat> findByBooking(Booking booking);

}
