package com.ham.HotelAppManagement.Repository;

import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Model.Review;
import com.ham.HotelAppManagement.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByHotel(Hotel hotel);

    List<Review> findByUser(User user);
}