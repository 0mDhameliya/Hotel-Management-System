package com.ham.HotelAppManagement.Mapper;

import com.ham.HotelAppManagement.Dto.RoomRequestDto;
import com.ham.HotelAppManagement.Dto.RoomResponseDto;
import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Model.Room;

public class RoomMapper {

    public static Room toEntity(RoomRequestDto dto, Hotel hotel) {

        return Room.builder()
                .roomNumber(dto.getRoomNumber())
                .roomType(dto.getRoomType())
                .pricePerNight(dto.getPricePerNight())
                .availabilityStatus(dto.getAvailabilityStatus())
                .maxGuests(dto.getMaxGuests())
                .hotel(hotel)
                .build();
    }

    public static RoomResponseDto toDto(Room room) {

        return RoomResponseDto.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .roomType(room.getRoomType())
                .pricePerNight(room.getPricePerNight())
                .availabilityStatus(room.getAvailabilityStatus())
                .maxGuests(room.getMaxGuests())
                .hotelName(room.getHotel().getName())
                .build();
    }
}