package com.example.touristguideapi.service;

import com.example.touristguideapi.model.TouristAttraction;
import com.example.touristguideapi.repository.TouristRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TouristService {
    private TouristRepository repository;

    public TouristService(TouristRepository repository) {
        this.repository = repository;
    }

    public List<TouristAttraction> getAllAttractions() {
        return repository.getAllAttractions();
    }

    public TouristAttraction getAttractionFromName(String name) {
        return repository.getAttractionFromName(name);
    }


    public void addAttraction(TouristAttraction touristAttraction) {
        return repository.addAttraction(touristAttraction);
    }

    public void editAttraction(){}

    public void removeAttraction(){}
}
