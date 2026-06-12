package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.railwayapp.Entity.Train;

import java.util.Optional;

public interface TrainRepository extends JpaRepository<Train,Long> {
    Optional<Train> findByTrainNumber(String trainNumber);

}
