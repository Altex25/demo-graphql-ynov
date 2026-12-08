package org.example.demograpql.service;

import lombok.RequiredArgsConstructor;
import org.example.demograpql.dto.ReviewInput;
import org.example.demograpql.entity.Review;
import org.example.demograpql.exception.NotFoundException;
import org.example.demograpql.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductService productService;

    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    public Review findById(Long id) {
        return reviewRepository.findById(id).orElseThrow(() -> new NotFoundException("Review", id));
    }

    public List<Review> findByProduct(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public Review create(ReviewInput input) {
        checkRating(input.rating());
        return reviewRepository.save(Review.builder()
                .author(input.author())
                .comment(input.comment())
                .rating(input.rating())
                .createdAt(LocalDateTime.now())
                .product(productService.findById(input.productId()))
                .build());
    }

    public Review update(Long id, ReviewInput input) {
        checkRating(input.rating());
        Review review = findById(id);
        review.setAuthor(input.author());
        review.setComment(input.comment());
        review.setRating(input.rating());
        review.setProduct(productService.findById(input.productId()));
        return reviewRepository.save(review);
    }

    public boolean delete(Long id) {
        findById(id);
        reviewRepository.deleteById(id);
        return true;
    }

    private void checkRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("rating must be between 1 and 5");
        }
    }
}
