package com.kimshin.restaurant_reservation_api.service;


import com.kimshin.restaurant_reservation_api.DTO.RestaurantResponse;
import com.kimshin.restaurant_reservation_api.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;




    public List<RestaurantResponse> getRestaurant() {
        return restaurantRepository.findAll().stream()
                .map(restaurant -> new RestaurantResponse(restaurant))
                .collect(Collectors.toList());
    }

}
