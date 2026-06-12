package rkt.org.railwayapp.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="coaches")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Coach {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String coachNumber;
    private String coachType;

    @OneToMany(mappedBy = "coach")
    private List<Seat> seats;

    @ManyToOne
    @JoinColumn(name = "train_id")
    private Train train;


}
