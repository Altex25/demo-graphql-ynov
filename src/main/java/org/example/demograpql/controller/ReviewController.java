package org.example.demograpql.controller;

import lombok.RequiredArgsConstructor;
import org.example.demograpql.dto.ReviewInput;
import org.example.demograpql.entity.Review;
import org.example.demograpql.service.ReviewService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @QueryMapping
    public List<Review> reviews() {
        return reviewService.findAll();
    }

    @QueryMapping
    public Review review(@Argument Long id) {
        return reviewService.findById(id);
    }

    @QueryMapping
    public List<Review> reviewsByProduct(@Argument Long productId) {
        return reviewService.findByProduct(productId);
    }

    @MutationMapping
    public Review createReview(@Argument ReviewInput input) {
        return reviewService.create(input);
    }

    @MutationMapping
    public Review updateReview(@Argument Long id, @Argument ReviewInput input) {
        return reviewService.update(id, input);
    }

    @MutationMapping
    public boolean deleteReview(@Argument Long id) {
        return reviewService.delete(id);
    }
}
