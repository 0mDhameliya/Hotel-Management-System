package com.ham.HotelAppManagement.Dto;


import com.ham.HotelAppManagement.Model.BookingStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDto {

    private Long id;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private Integer totalGuests;

    private Double totalAmount;

    private BookingStatus bookingStatus;

    private LocalDateTime bookingDate;

    private String userName;

    private String roomNumber;
}