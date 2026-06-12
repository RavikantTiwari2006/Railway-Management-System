package rkt.org.railwayapp.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.railwayapp.Entity.Station;
import rkt.org.railwayapp.Service.StationService;

import java.util.List;

@RestController
@RequestMapping("/api/station")
public class StationController {
    private final StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }
    @PostMapping
        public ResponseEntity<Station> addStation(@RequestBody Station station){
            return new ResponseEntity<>(stationService.addStation(station), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
        public ResponseEntity<Station> updateStation(@RequestBody Station stationUpdated,@PathVariable Long id){
        return new ResponseEntity<>(stationService.updateStation(stationUpdated, id),HttpStatus.OK);
        }
    @GetMapping("/{id}")
        public ResponseEntity<Station> getById(@PathVariable Long id){
        return new ResponseEntity<>(stationService.getById(id),HttpStatus.OK);
        }
    @GetMapping
        public ResponseEntity<List<Station>> getAllStation(){
        return new ResponseEntity<>(stationService.getAllStations(),HttpStatus.OK);
        }
    @DeleteMapping ("/{id}")
        public void deleteStation(@PathVariable Long id){
         stationService.deleteStation(id);
        }
}
