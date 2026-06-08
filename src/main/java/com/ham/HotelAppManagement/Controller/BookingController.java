package com.ham.HotelAppManagement.Controller;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import com.ham.HotelAppManagement.Dto.BookingRequestDto;
import com.ham.HotelAppManagement.Dto.BookingResponseDto;
import com.ham.HotelAppManagement.Mapper.BookingMapper;
import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Model.BookingStatus;
import com.ham.HotelAppManagement.Model.Room;
import com.ham.HotelAppManagement.Model.User;
import com.ham.HotelAppManagement.Service.BookingService;
import com.ham.HotelAppManagement.Service.RoomService;
import com.ham.HotelAppManagement.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;
    private final RoomService roomService;

    @GetMapping
    public List<BookingResponseDto> getAllBookings() {
        return bookingService.getAllBookings()
                .stream()
                .map(BookingMapper::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public BookingResponseDto createBooking(@RequestBody BookingRequestDto dto) {

        User user = userService.getUserById(dto.getUserId());

        Room room = roomService.getRoomById(dto.getRoomId());

        long days = ChronoUnit.DAYS.between(
                dto.getCheckInDate(),
                dto.getCheckOutDate()
        );

        double totalAmount = days * room.getPricePerNight();

        Booking booking = Booking.builder()
                .checkInDate(dto.getCheckInDate())
                .checkOutDate(dto.getCheckOutDate())
                .totalGuests(dto.getTotalGuests())
                .totalAmount(totalAmount)
                .bookingStatus(BookingStatus.CONFIRMED)
                .bookingDate(LocalDateTime.now())
                .user(user)
                .room(room)
                .build();

        return BookingMapper.toDto(
                bookingService.createBooking(booking)
        );
    }
}