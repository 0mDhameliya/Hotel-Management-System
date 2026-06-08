package com.ham.HotelAppManagement.Mapper;


import com.ham.HotelAppManagement.Dto.HotelRequestDto;
import com.ham.HotelAppManagement.Dto.HotelResponseDto;
import com.ham.HotelAppManagement.Model.Hotel;

public class HotelMapper {

    public static Hotel toEntity(HotelRequestDto dto) {
        return Hotel.builder()
                .name(dto.getName())
                .location(dto.getLocation())
                .description(dto.getDescription())
                .rating(dto.getRating())
                .contactNumber(dto.getContactNumber())
                .email(dto.getEmail())
                .amenities(dto.getAmenities())
                .build();
    }

    public static HotelResponseDto toDto(Hotel hotel) {
        return HotelResponseDto.builder()
                .id(hotel.getId())
                .name(hotel.getName())
                .location(hotel.getLocation())
                .description(hotel.getDescription())
                .rating(hotel.getRating())
                .contactNumber(hotel.getContactNumber())
                .email(hotel.getEmail())
                .amenities(hotel.getAmenities())
                .build();
    }
}