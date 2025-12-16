package com.cravewise.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cravewise.model.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
}
