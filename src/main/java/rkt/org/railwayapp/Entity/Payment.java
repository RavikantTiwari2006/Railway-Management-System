package rkt.org.railwayapp.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@Entity
@Table(name="payments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String transactionId;
    @Column(nullable = false)
    private Double paymentAmount;
    @Column(nullable = false)
    private String paymentStatus;
    @Column(nullable = false)
    private String paymentMethod;
    @Column(nullable = false)
    private LocalDateTime paymentDateTime;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;


}
