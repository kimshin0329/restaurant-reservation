package com.kimshin.restaurant_reservation_api.repository;

import com.kimshin.restaurant_reservation_api.domain.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}
