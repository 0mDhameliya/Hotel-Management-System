package com.ham.HotelAppManagement.Service;

import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;

    // Get All Bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get Booking By Id
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    // Create Booking
    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // Update Booking
    public Booking updateBooking(Long id, Booking updatedBooking) {

        Booking booking = getBookingById(id);

        booking.setCheckInDate(updatedBooking.getCheckInDate());
        booking.setCheckOutDate(updatedBooking.getCheckOutDate());
        booking.setTotalGuests(updatedBooking.getTotalGuests());
        booking.setTotalAmount(updatedBooking.getTotalAmount());
        booking.setBookingStatus(updatedBooking.getBookingStatus());
        booking.setBookingDate(updatedBooking.getBookingDate());
        booking.setUser(updatedBooking.getUser());
        booking.setRoom(updatedBooking.getRoom());

        return bookingRepository.save(booking);
    }

    // Delete Booking
    public void deleteBooking(Long id) {

        Booking booking = getBookingById(id);

        bookingRepository.delete(booking);
    }
}