package com.rajnibhatia.smartbabysitting.controller;

import com.rajnibhatia.smartbabysitting.dto.CreateReviewRequest;
import com.rajnibhatia.smartbabysitting.dto.ReviewDTO;
import com.rajnibhatia.smartbabysitting.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // -------------------------------------------------------
    // 1. Parent creates review after completed booking
    // -------------------------------------------------------
    @PostMapping
    public ResponseEntity<ReviewDTO> createReview(
            @RequestBody CreateReviewRequest req
    ) {
        return ResponseEntity.ok(reviewService.createReview(req));
    }

    // -------------------------------------------------------
    // 2. Get review by ID
    // -------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<ReviewDTO> getReviewById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(reviewService.getReviewById(id));
    }

    // -------------------------------------------------------
    // 3. View all reviews for a babysitter
    // -------------------------------------------------------
    @GetMapping("/babysitter/{babysitterId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByBabysitter(
            @PathVariable Long babysitterId
    ) {
        return ResponseEntity.ok(reviewService.getReviewsForBabysitter(babysitterId));
    }

    // -------------------------------------------------------
    // 4. View all reviews created by a parent
    // -------------------------------------------------------
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByParent(
            @PathVariable Long parentId
    ) {
        return ResponseEntity.ok(reviewService.getReviewsByParent(parentId));
    }

    // -------------------------------------------------------
    // 5. Admin fetches ALL reviews
    // -------------------------------------------------------
    @GetMapping("/all")
    public ResponseEntity<List<ReviewDTO>> getAll() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }
}


