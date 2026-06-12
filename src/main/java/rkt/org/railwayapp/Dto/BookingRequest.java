package rkt.org.railwayapp.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class BookingRequest {
    private Long trainId;
    private  Long userId;
    private Long sourceStationId;
    private Long destinationStationId;
    private List<Long> seatIds;
    private String paymentMethod;


}
