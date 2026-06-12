package rkt.org.railwayapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rkt.org.railwayapp.Entity.Route;
import rkt.org.railwayapp.Entity.Station;
import rkt.org.railwayapp.Entity.Train;
import rkt.org.railwayapp.Exception.TrainNotFoundException;
import rkt.org.railwayapp.Repository.RouteRepository;
import rkt.org.railwayapp.Repository.StationRepository;
import rkt.org.railwayapp.Repository.TrainRepository;

import java.util.List;

@Service
public class RouteService {
    @Autowired
    private RouteRepository routeRepository;
    @Autowired
    private StationRepository stationRepository;
    @Autowired
    private TrainRepository trainRepository;
    public Route addRoute(Route route){
         Station existingStation = stationRepository.findById(route.getStation().getId())
                 .orElseThrow(()->new RuntimeException("Station Not Found"));
         Train existingTrain = trainRepository.findById(route.getTrain().getId())
                 .orElseThrow(()->new TrainNotFoundException("Train Not Found"));

         if(routeRepository.existsByTrainAndStopNumber(existingTrain , route.getStopNumber()))
        {
             throw new RuntimeException("Stop Number already exists ");
        }
          route.setTrain(existingTrain);
         route.setStation(existingStation);

        return routeRepository.save(route);
    }

    public Route updateRoute(Long id ,Route updatedRoute){
        Route route = routeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Route not found "));

        route.setStation(updatedRoute.getStation());
        route.setTrain(updatedRoute.getTrain());
        route.setStopNumber(updatedRoute.getStopNumber());
        route.setArrivalTime(updatedRoute.getArrivalTime());
        route.setDepartureTime(updatedRoute.getDepartureTime());

        return routeRepository.save(route);
    }

    public Route findById(Long id){
        return routeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Route not found "));
    }

    public List<Route> findAll(){
        return routeRepository.findAll();
    }

    }

