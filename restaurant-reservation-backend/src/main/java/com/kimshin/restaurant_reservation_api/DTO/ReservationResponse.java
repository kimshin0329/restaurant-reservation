package com.kimshin.restaurant_reservation_api.DTO;


import com.kimshin.restaurant_reservation_api.domain.Reservation;
import com.kimshin.restaurant_reservation_api.domain.SeatType;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
public class ReservationResponse {

    private Long reservationId;
    private String bookerName;
    private LocalDate reservationDate;
    private LocalTime reservationTime;
    private int headcount;
    private SeatType seatType;
    private Long restaurantId;


    public ReservationResponse(Reservation reservation) {
        this.reservationId = reservation.getId();
        this.bookerName = reservation.getBookerName();
        this.reservationDate = reservation.getReservationDate();
        this.reservationTime = reservation.getReservationTime();
        this.headcount = reservation.getHeadcount();
        this.seatType = reservation.getSeatType();
        this.restaurantId = reservation.getRestaurant().getId();
    }

}
