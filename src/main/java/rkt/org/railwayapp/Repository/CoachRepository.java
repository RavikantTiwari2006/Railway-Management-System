package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.railwayapp.Entity.Coach;

import java.util.Optional;

public interface CoachRepository extends JpaRepository<Coach,Long> {

}
