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
    }

    public List<TouristAttraction> getAllAttractions() {
        return attractions;
    }

    public TouristAttraction getAttractionFromName(String name) {
        for (TouristAttraction attraction : attractions) {
            if (attraction.getName().equalsIgnoreCase(name)) {
                return attraction;
            }
        }
        return null;
    }

    public void addAttraction(TouristAttraction touristAttraction) {
        attractions.add(new TouristAttraction(touristAttraction.getName(), touristAttraction.getDescription()));
    }

    public void editAttraction() {

    }

    public void removeAttraction() {

    }
}