package rkt.org.railwayapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rkt.org.railwayapp.Entity.Coach;
import rkt.org.railwayapp.Entity.Train;
import rkt.org.railwayapp.Repository.CoachRepository;
import rkt.org.railwayapp.Repository.TrainRepository;

@Service
public class CoachService {
    @Autowired
    private CoachRepository coachRepository;
    @Autowired
    private TrainRepository trainRepository;
    public Coach addCoach(Coach coachRequest){
        Train train = trainRepository.findById(
                        coachRequest.getTrain().getId())
                .orElseThrow(() ->
                        new RuntimeException("Train not found"));
        Coach coach = new Coach();
        coach.setCoachNumber(coachRequest.getCoachNumber());
        coach.setCoachType(coachRequest.getCoachType());
        coach.setTrain(train);

        return coachRepository.save(coach);
    }
}
