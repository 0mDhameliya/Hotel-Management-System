package com.ham.HotelAppManagement.Service;

import com.ham.HotelAppManagement.Model.Review;
import com.ham.HotelAppManagement.Repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }

    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }

    public Review updateReview(Long id, Review updatedReview) {
        Review review = getReviewById(id);

        review.setRating(updatedReview.getRating());
        review.setComment(updatedReview.getComment());
        review.setReviewDate(updatedReview.getReviewDate());
        review.setUser(updatedReview.getUser());
        review.setHotel(updatedReview.getHotel());

        return reviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}