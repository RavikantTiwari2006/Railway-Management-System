package rkt.org.railwayapp.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rkt.org.railwayapp.Entity.Route;
import rkt.org.railwayapp.Entity.Train;
import rkt.org.railwayapp.Service.RouteService;

import java.util.List;

@RestController
@RequestMapping("/api/route")
public class RouteController {
    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping
    public ResponseEntity<Route> addRoute(@RequestBody Route route) {
        return new ResponseEntity<>(routeService.addRoute(route), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Route> updateRoute(@PathVariable Long id , @RequestBody Route updatedRoute){
        return new ResponseEntity<>(routeService.updateRoute(id, updatedRoute),HttpStatus.OK);
    }
    @GetMapping
    public List<Route> getAllRoute(){
        return routeService.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Route> getRouteById(@PathVariable Long id){
        return new ResponseEntity<>(routeService.findById(id),HttpStatus.OK);
    }

}
