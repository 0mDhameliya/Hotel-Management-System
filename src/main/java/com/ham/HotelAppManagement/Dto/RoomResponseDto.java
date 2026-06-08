package com.ham.HotelAppManagement.Dto;


import com.ham.HotelAppManagement.Model.RoomAvailabilityStatus;
import com.ham.HotelAppManagement.Model.RoomType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomResponseDto {

    private Long id;

    private String roomNumber;

    private RoomType roomType;

    private Double pricePerNight;

    private RoomAvailabilityStatus availabilityStatus;

    private Integer maxGuests;

    private String hotelName;
}