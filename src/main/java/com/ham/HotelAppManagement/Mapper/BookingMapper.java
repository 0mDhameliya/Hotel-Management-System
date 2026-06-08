package com.ham.HotelAppManagement.Mapper;

import com.ham.HotelAppManagement.Dto.BookingRequestDto;
import com.ham.HotelAppManagement.Dto.BookingResponseDto;
import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Model.Room;
import com.ham.HotelAppManagement.Model.User;

public class BookingMapper {

    public static Booking toEntity(BookingRequestDto dto, User user, Room room) {
        return Booking.builder()
                .checkInDate(dto.getCheckInDate())
                .checkOutDate(dto.getCheckOutDate())
                .totalAmount(dto.getTotalAmount())
                .bookingStatus(dto.getBookingStatus())
                .bookingDate(dto.getBookingDate())
                .user(user)
                .room(room)
                .build();
    }

    public static BookingResponseDto toDto(Booking booking) {
        return BookingResponseDto.builder()
                .id(booking.getId())
                .checkInDate(booking.getCheckInDate())
                .checkOutDate(booking.getCheckOutDate())
                .totalAmount(booking.getTotalAmount())
                .bookingStatus(booking.getBookingStatus())
                .bookingDate(booking.getBookingDate())
                .userName(booking.getUser().getName())
                .roomNumber(booking.getRoom().getRoomNumber())
                .build();
    }
}