package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rkt.org.railwayapp.Entity.Station;

import java.util.Optional;


@Repository
public interface StationRepository extends JpaRepository<Station,Long> {

    Optional<Station> findByCode(String code);
}
