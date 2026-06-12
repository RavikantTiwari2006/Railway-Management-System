package rkt.org.railwayapp.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.railwayapp.Entity.Train;
import rkt.org.railwayapp.Service.BookingService;
import rkt.org.railwayapp.Service.TrainService;

import java.util.List;

@RestController
@RequestMapping("/train")
public class TrainController {
    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @PostMapping
    public ResponseEntity<Train> addTrain(@RequestBody Train train) {
        return new ResponseEntity<>(trainService.addTrain(train), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Train> updateTrain(@RequestBody Train updatedtrain,@PathVariable Long id){
        return new ResponseEntity<>(trainService.updateTrain(updatedtrain,id),HttpStatus.OK);
    }
    @GetMapping
    public List<Train> getAllTrains(){
        return trainService.getAllTrains();
    }

}