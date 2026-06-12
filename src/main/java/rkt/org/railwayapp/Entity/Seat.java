package rkt.org.railwayapp.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="seats")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer seatNumber;
    private String berthType;
    @Column(nullable = false)
    private Double totalFare;
    @ManyToOne
    @JoinColumn(name = "coach_id",nullable = false)
    private Coach coach;
    @ManyToOne
    @JoinColumn(name = "train_id",nullable = false)
    private Train train;
    private String status;
    private Boolean isAvailable;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    @JsonIgnore
    private Booking booking;


}
