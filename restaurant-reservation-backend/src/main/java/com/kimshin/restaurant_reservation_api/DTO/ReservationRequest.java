package com.kimshin.restaurant_reservation_api.DTO;


import com.kimshin.restaurant_reservation_api.domain.SeatType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
public class ReservationRequest {
    @NotNull(message = " 예약 날짜를 입력해주세요.")
    private LocalDate reservationDate;
    @NotNull(message = " 예약 시간을 입력해주세요.")
    private LocalTime reservationTime;
    @Min(1)
    private int headcount;
    @NotNull(message = "방 종류를 선택해주세요.")
    private SeatType seatType;

    @NotNull(message = "식당을 선택해주세요.")
    private Long restaurantId;


}
