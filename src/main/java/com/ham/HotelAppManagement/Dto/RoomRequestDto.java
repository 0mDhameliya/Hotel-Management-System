package com.ham.HotelAppManagement.Dto;

import com.ham.HotelAppManagement.Model.RoomAvailabilityStatus;
import com.ham.HotelAppManagement.Model.RoomType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomRequestDto {

    private String roomNumber;

    private RoomType roomType;

    private Double pricePerNight;

    private RoomAvailabilityStatus availabilityStatus;

    private Integer maxGuests;

    private Long hotelId;
}