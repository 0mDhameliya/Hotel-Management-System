package com.ham.HotelAppManagement.Mapper;

import com.ham.HotelAppManagement.Dto.ReviewRequestDto;
import com.ham.HotelAppManagement.Dto.ReviewResponseDto;
import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Model.Review;
import com.ham.HotelAppManagement.Model.User;

import java.time.LocalDateTime;

public class ReviewMapper {

    public static Review toEntity(ReviewRequestDto dto, User user, Hotel hotel) {
        return Review.builder()
                .rating(dto.getRating())
                .comment(dto.getComment())
                .reviewDate(LocalDateTime.now())
                .user(user)
                .hotel(hotel)
                .build();
    }

    public static ReviewResponseDto toDto(Review review) {
        return ReviewResponseDto.builder()
                .id(review.getId())
                .rating(review.getRating())
                .comment(review.getComment())
                .reviewDate(review.getReviewDate())
                .userName(review.getUser().getName())
                .hotelName(review.getHotel().getName())
                .build();
    }
}
