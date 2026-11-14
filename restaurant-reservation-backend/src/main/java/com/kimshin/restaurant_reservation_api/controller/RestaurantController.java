package com.kimshin.restaurant_reservation_api.controller;

import com.kimshin.restaurant_reservation_api.DTO.RestaurantResponse;
import com.kimshin.restaurant_reservation_api.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/restaurant")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;


    // 식당 등록 신청 정보 불러오기
    @GetMapping
    public List<RestaurantResponse> getRestaurant(){
        return restaurantService.getRestaurant();

    }
}
