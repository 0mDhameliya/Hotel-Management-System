package com.ham.HotelAppManagement.Repository;

import com.ham.HotelAppManagement.Model.Booking;
import com.ham.HotelAppManagement.Model.BookingStatus;
import com.ham.HotelAppManagement.Model.Room;
import com.ham.HotelAppManagement.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUser(User user);

    List<Booking> findByRoom(Room room);

    List<Booking> findByBookingStatus(BookingStatus bookingStatus);

    List<Booking> findByUserAndBookingStatus(User user, BookingStatus bookingStatus);
}