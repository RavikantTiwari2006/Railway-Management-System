package rkt.org.railwayapp.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.railwayapp.Entity.Seat;
import rkt.org.railwayapp.Service.SeatService;

import java.util.List;

@RestController
@RequestMapping("/api/seat")
public class SeatController {
    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping
    public ResponseEntity<Seat> addSeat(@RequestBody Seat seat) {
        return new ResponseEntity<>(seatService.addSeat(seat), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Seat> updateSeat(@RequestBody Seat updateSeat , @PathVariable Long id) {
        return new ResponseEntity<>(seatService.updateSeat(updateSeat, id),HttpStatus.OK);
    }
    @GetMapping("/{trainId}")
    public List<Seat> getAvailableSeats(@PathVariable Long trainId) {
        return seatService.getAvailableSeats(trainId);
    }
    @GetMapping()
    public List<Seat> getAllSeat(){
        return seatService.findAllSeats();
        }

}
