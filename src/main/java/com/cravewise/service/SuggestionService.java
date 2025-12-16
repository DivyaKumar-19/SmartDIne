package com.cravewise.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cravewise.model.Restaurant;
import com.cravewise.repository.RestaurantRepository;

@Service
public class SuggestionService {

    private final RestaurantRepository repo;

    public SuggestionService(RestaurantRepository repo) {
        this.repo = repo;
    }

    public List<Restaurant> suggest(String query) {
        String bestFor = UserIntentAnalyzer.detectBestFor(query);
        String price = UserIntentAnalyzer.detectPrice(query);

        return repo.findAll().stream()
                .filter(r -> bestFor.equalsIgnoreCase("Any")
                        || r.getBestFor().equalsIgnoreCase(bestFor))
                .filter(r -> price.equalsIgnoreCase("ANY")
                        || r.getPrice().equalsIgnoreCase(price))
                .collect(Collectors.toList());
    }

    public Restaurant surprise() {
        List<Restaurant> list = repo.findAll();

        if (list.isEmpty()) {
            throw new RuntimeException("No restaurants found in database");
        }

        return list.get((int) (Math.random() * list.size()));
    }
}
