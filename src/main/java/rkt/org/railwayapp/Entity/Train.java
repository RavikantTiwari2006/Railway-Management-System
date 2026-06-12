package rkt.org.railwayapp.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="trains")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Train {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String trainName;
    @Column(nullable = false,unique = true)
    private String trainNumber;
    @ManyToOne
    @JoinColumn(name = "source_station_id")
    private Station sourceStation;
    @ManyToOne
    @JoinColumn(name = "destination_station_id")
    private Station destinationStation;

    @OneToMany(mappedBy = "train")
    @JsonIgnore
    private List<Coach> coaches;

    @OneToMany(mappedBy = "train")
    private List<Booking> bookings;
}
