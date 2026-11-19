package com.kimshin.restaurant_reservation_api.repository;

import com.kimshin.restaurant_reservation_api.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
