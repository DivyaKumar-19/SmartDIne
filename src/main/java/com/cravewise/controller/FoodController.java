package com.cravewise.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cravewise.model.Restaurant;
import com.cravewise.service.SuggestionService;

@RestController
@RequestMapping("/api/food")
@CrossOrigin(origins = "*")
public class FoodController {

    private final SuggestionService suggestionService;

    public FoodController(SuggestionService suggestionService) {
        this.suggestionService = suggestionService;
    }

    // Example:
    // http://localhost:8081/api/food/search?query=pizza
    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> searchFood(
            @RequestParam("query") String query) {

        return ResponseEntity.ok(suggestionService.suggest(query));
    }

    // Example:
    // http://localhost:8081/api/food/surprise
    @GetMapping("/surprise")
    public ResponseEntity<Restaurant> surpriseFood() {

        return ResponseEntity.ok(suggestionService.surprise());
    }
}
