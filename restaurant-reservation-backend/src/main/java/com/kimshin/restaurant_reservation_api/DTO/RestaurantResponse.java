package com.kimshin.restaurant_reservation_api.DTO;

import com.kimshin.restaurant_reservation_api.domain.Restaurant;
import lombok.Getter;

@Getter
public class RestaurantResponse {

    private Long id;

    private String restaurantName;
    private String restaurantPhone;
    private String restaurantAddress;


    public RestaurantResponse(Restaurant restaurant){
        this.id = restaurant.getId();
        this.restaurantName = restaurant.getRestaurantName();
        this.restaurantPhone = restaurant.getRestaurantPhone();
        this.restaurantAddress = restaurant.getRestaurantAddress();
    }
}

