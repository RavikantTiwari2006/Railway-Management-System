package rkt.org.railwayapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rkt.org.railwayapp.Entity.Station;
import rkt.org.railwayapp.Entity.Train;
import rkt.org.railwayapp.Exception.TrainNotFoundException;
import rkt.org.railwayapp.Repository.StationRepository;
import rkt.org.railwayapp.Repository.TrainRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainService {
    @Autowired
    private TrainRepository trainRepository;
    @Autowired
    private StationRepository stationRepository;

    public Train addTrain(Train train){
    if(trainRepository.findByTrainNumber(train.getTrainNumber()).isPresent()){
        throw new RuntimeException("Train already ");
    }
    Long sourceStationId = train.getSourceStation().getId();
        Station sourceStation = stationRepository.findById(sourceStationId)
                .orElseThrow(()->new RuntimeException("Source Station not found"));

    Long destinationStationId = train.getDestinationStation().getId();
        Station destinationStation = stationRepository.findById(destinationStationId)
                .orElseThrow(()->new RuntimeException("Destination Station not found"));

    train.setSourceStation(sourceStation);
    train.setDestinationStation(destinationStation);
        return trainRepository.save(train);
    }

    public Train updateTrain(Train updatedtrain,  Long id){
        Train train = trainRepository.findById(id)
                .orElseThrow(()-> new TrainNotFoundException("Train not Found"));

        train.setTrainNumber(updatedtrain.getTrainNumber());
        train.setTrainName(updatedtrain.getTrainName());
        train.setCoaches(updatedtrain.getCoaches());
        train.setSourceStation(updatedtrain.getSourceStation());
        train.setDestinationStation(updatedtrain.getDestinationStation());

        return trainRepository.save(train);
    }
    public List<Train> getAllTrains(){
        return trainRepository.findAll();
    }
    public Train searchTrain(Long id){
        return trainRepository.findById(id)
                .orElseThrow(()-> new TrainNotFoundException("Train not Found"));

    }
    public void deleteTrain(Long id){
        Train train = trainRepository.findById(id)
                .orElseThrow(()-> new TrainNotFoundException("Train not Found"));
      trainRepository.deleteById(id);

    }

    }

