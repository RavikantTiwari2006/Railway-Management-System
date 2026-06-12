package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.railwayapp.Entity.Booking;
 import java.util.*;
public interface BookingRepository extends JpaRepository<Booking,Long> {
  Optional< Booking> findByBookingNumber(String bookingNumber);
}
