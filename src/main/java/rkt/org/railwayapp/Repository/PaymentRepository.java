package rkt.org.railwayapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rkt.org.railwayapp.Entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
