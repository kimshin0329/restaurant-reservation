package com.kimshin.restaurant_reservation_api.domain;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;


@Entity
@Getter
public class Reservation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookerName;
    private LocalDate reservationDate;
    private LocalTime reservationTime;
    private int headcount;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;



    // 기본 생성자
    protected Reservation() {}

    public Reservation(
            String bookerName,
            LocalDate reservationDate,
            LocalTime reservationTime,
            int headcount,
            SeatType seatType,
            Member member,
            Restaurant restaurant
            ){
        this.bookerName = bookerName;
        this.reservationDate = reservationDate;
        this.reservationTime = reservationTime;
        this.headcount = headcount;
        this.seatType = seatType;
        this.member = member;
        this.restaurant = restaurant;

    }



}
