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

    public TouristAttraction getAttractionFromName(String attractionName) {
        return repository.getAttractionFromName(attractionName);
    }

    public TouristAttraction addAttraction(TouristAttraction touristAttraction) {
        return repository.addAttraction(touristAttraction);
    }

    public TouristAttraction updateAttractionName(TouristAttraction attraction, String newName) {
        attraction.setName(newName);
        return attraction;
    }

    public TouristAttraction updateAttractionDescription(TouristAttraction attraction, String newDescription) {
        attraction.setDescription(newDescription);
        return attraction;
    }

    public TouristAttraction deleteAttraction(TouristAttraction attraction) {
        repository.deleteAttraction(attraction);
        return attraction;
    }
}
