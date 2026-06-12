package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.railwayapp.Entity.Route;
import rkt.org.railwayapp.Entity.Station;
import rkt.org.railwayapp.Entity.Train;

import java.util.Optional;

public interface RouteRepository extends JpaRepository<Route,Long> {
    boolean existsByTrainAndStopNumber(Train train, Integer stopNumber);
    Optional<Route> findByTrainAndStation(Train train , Station station);
}
