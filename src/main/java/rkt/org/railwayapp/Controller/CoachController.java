package rkt.org.railwayapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rkt.org.railwayapp.Entity.Coach;
import rkt.org.railwayapp.Service.CoachService;

@RestController
@RequestMapping("/api/coach")
public class CoachController {
    @Autowired
    private CoachService coachService;
    @PostMapping
    public ResponseEntity<Coach> addCoach(@RequestBody Coach coach){
        return new ResponseEntity<>(coachService.addCoach(coach), HttpStatus.CREATED);
    }
}
