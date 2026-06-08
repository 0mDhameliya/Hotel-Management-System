package com.ham.HotelAppManagement.Repository;

import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Model.Room;
import com.ham.HotelAppManagement.Model.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotel(Hotel hotel);

    List<Room> findByRoomType(RoomType roomType);

    List<Room> findByAvailabilityStatus(Boolean availabilityStatus);

    List<Room> findByHotelAndAvailabilityStatus(Hotel hotel, Boolean availabilityStatus);
}