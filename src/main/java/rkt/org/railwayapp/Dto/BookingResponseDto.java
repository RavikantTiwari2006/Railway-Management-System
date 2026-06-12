package rkt.org.railwayapp.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponseDto {
    private LocalDateTime bookingDateTime;
    private String bookingStatus;
    private String bookingNumber;
    private String trainNumber;
    private String username;
    private List<SeatResponse> responses;
}
