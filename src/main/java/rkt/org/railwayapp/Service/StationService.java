package rkt.org.railwayapp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rkt.org.railwayapp.Entity.Station;
import rkt.org.railwayapp.Repository.StationRepository;

import java.util.List;

@Service
public class StationService {
    @Autowired
    private StationRepository stationRepository;

    public Station addStation(Station station){
        if(stationRepository.findByCode(station.getCode()).isPresent()){
            throw new RuntimeException("Station code already exists");
        }
        return stationRepository.save(station);
    }
    public Station updateStation(Station stationUpdated,Long id){
        Station station = stationRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Station not found "));

        station.setCode(stationUpdated.getCode());
        station.setStationName(stationUpdated.getStationName());
        station.setCity(stationUpdated.getCity());

        return stationRepository.save(station);
    }
    public Station getById(Long id){
        return stationRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Station not found"));
    }
    public List<Station> getAllStations(){
        return stationRepository.findAll();
    }

    public void deleteStation(Long id ){
        Station station = stationRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Station not found "));
        stationRepository.deleteById(id);
    }
}
