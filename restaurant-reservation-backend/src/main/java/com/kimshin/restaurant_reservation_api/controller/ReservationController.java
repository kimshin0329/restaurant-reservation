package com.kimshin.restaurant_reservation_api.controller;

import com.kimshin.restaurant_reservation_api.DTO.ReservationRequest;
import com.kimshin.restaurant_reservation_api.DTO.ReservationResponse;
import com.kimshin.restaurant_reservation_api.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservation")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ReservationResponse createReservation(
            @RequestBody ReservationRequest request
    ) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        Long memberId = Long.valueOf(authentication.getName());

        return reservationService.createReservation(request, memberId);
    }
}