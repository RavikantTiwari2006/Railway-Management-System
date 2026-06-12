package rkt.org.railwayapp.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatResponse {

    private Integer seatNumber;
    private String berthType;
    private Double totalFare;
    private Long seatId;

}
