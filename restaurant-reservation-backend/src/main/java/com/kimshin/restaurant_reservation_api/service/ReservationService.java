package com.kimshin.restaurant_reservation_api.service;

import com.kimshin.restaurant_reservation_api.DTO.ReservationRequest;
import com.kimshin.restaurant_reservation_api.DTO.ReservationResponse;
import com.kimshin.restaurant_reservation_api.domain.Member;
import com.kimshin.restaurant_reservation_api.domain.Reservation;
import com.kimshin.restaurant_reservation_api.domain.Restaurant;
import com.kimshin.restaurant_reservation_api.repository.MemberRepository;
import com.kimshin.restaurant_reservation_api.repository.ReservationRepository;
import com.kimshin.restaurant_reservation_api.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final MemberRepository memberRepository;
    private final RestaurantRepository restaurantRepository;

    public ReservationResponse createReservation(
            ReservationRequest request,
            Long memberId
    ) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new IllegalArgumentException("식당을 찾을 수 없습니다."));

        Reservation reservation = new Reservation(
                member.getName(),
                request.getReservationDate(),
                request.getReservationTime(),
                request.getHeadcount(),
                request.getSeatType(),
                member,
                restaurant
        );

        Reservation savedReservation = reservationRepository.save(reservation);

        return new ReservationResponse(savedReservation);
    }
}