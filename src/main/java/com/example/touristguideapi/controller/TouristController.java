package com.example.touristguideapi.controller;

import com.example.touristguideapi.model.TouristAttraction;
import com.example.touristguideapi.service.TouristService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("attractions")
public class TouristController {
    private TouristService service;

    public TouristController(TouristService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<TouristAttraction>> getAttractions() {
        List<TouristAttraction> attractions = service.getAllAttractions();
        return new ResponseEntity<>(attractions, HttpStatus.OK);
    }

    @GetMapping({"{name}"})
    public ResponseEntity<TouristAttraction> getAttractionFromName(@PathVariable String name) {
        TouristAttraction attraction = service.getAttractionFromName(name);
        if (attraction == null) {
            return new ResponseEntity<>(attraction, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(attraction, HttpStatus.OK);
    }

    @PostMapping("add")
    public ResponseEntity<TouristAttraction> addAttraction(@RequestBody TouristAttraction touristAttraction) {
        service.addAttraction(touristAttraction);
        return new ResponseEntity<>(touristAttraction, HttpStatus.CREATED);
    }

    @PostMapping("updateName/{attractionName}")
    public ResponseEntity<TouristAttraction> updateAttractionName(@PathVariable String attractionName, @RequestBody String newName){
        TouristAttraction attraction = service.getAttractionFromName(attractionName);
        service.updateAttractionName(attraction, newName);
        return new ResponseEntity<>(attraction, HttpStatus.OK);
    }

    @PostMapping("updateDescription/{attractionName}")
    public ResponseEntity<TouristAttraction> updateAttractionDescription(@PathVariable String attractionName, @RequestBody String newDescription){
        TouristAttraction attraction = service.getAttractionFromName(attractionName);
        service.updateAttractionDescription(attraction, newDescription);
        return new ResponseEntity<>(attraction, HttpStatus.OK);
    }

    @PostMapping("delete/{attractionName}")
    public ResponseEntity<TouristAttraction> deleteAttraction(@PathVariable String attractionName) {
        TouristAttraction attraction = service.getAttractionFromName(attractionName);
        service.deleteAttraction(attraction);
        return new ResponseEntity<>(attraction, HttpStatus.OK);
    }
}
