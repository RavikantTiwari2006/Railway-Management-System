package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rkt.org.railwayapp.Entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);
}
