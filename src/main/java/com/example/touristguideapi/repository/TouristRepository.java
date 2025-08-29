package com.example.touristguideapi.repository;

import com.example.touristguideapi.model.TouristAttraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TouristRepository {
    private List<TouristAttraction> attractions = new ArrayList<>();

    public TouristRepository(List<TouristAttraction> attractions) {
        this.attractions = attractions;
        attractions.add(new TouristAttraction("Tivoli","Forlystelsespark"));
        attractions.add(new TouristAttraction("Den lille havfrue","Statue"));
        attractions.add(new TouristAttraction("Strøget","Shopping"));
        attractions.add(new TouristAttraction("Nyhavn","Restauranter"));
    }

    public List<TouristAttraction> getAllAttractions() {
        return attractions;
    }

    public TouristAttraction getAttractionFromName(String attractionName) {
        for (TouristAttraction attraction : attractions) {
            if (attraction.getName().equalsIgnoreCase(attractionName)) {
                return attraction;
            }
        }
        return null;
    }

    public TouristAttraction addAttraction(TouristAttraction touristAttraction) {
        attractions.add(touristAttraction);
        return touristAttraction;
    }

    public TouristAttraction deleteAttraction(TouristAttraction touristAttraction) {
        attractions.remove(touristAttraction);
        return touristAttraction;
    }
}