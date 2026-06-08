package com.ham.HotelAppManagement.Controller;

import com.ham.HotelAppManagement.Dto.ReviewRequestDto;
import com.ham.HotelAppManagement.Dto.ReviewResponseDto;
import com.ham.HotelAppManagement.Mapper.ReviewMapper;
import com.ham.HotelAppManagement.Model.Hotel;
import com.ham.HotelAppManagement.Model.Review;
import com.ham.HotelAppManagement.Model.User;
import com.ham.HotelAppManagement.Service.HotelService;
import com.ham.HotelAppManagement.Service.ReviewService;
import com.ham.HotelAppManagement.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final UserService userService;
    private final HotelService hotelService;

    @PostMapping
    public ReviewResponseDto createReview(@RequestBody ReviewRequestDto dto) {
        User user = userService.getUserById(dto.getUserId());
        Hotel hotel = hotelService.getHotelById(dto.getHotelId());

        Review review = ReviewMapper.toEntity(dto, user, hotel);
        return ReviewMapper.toDto(reviewService.createReview(review));
    }
}