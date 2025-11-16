package com.rajnibhatia.smartbabysitting.service;

import com.rajnibhatia.smartbabysitting.dto.CreateReviewRequest;
import com.rajnibhatia.smartbabysitting.dto.ReviewDTO;
import com.rajnibhatia.smartbabysitting.model.*;
import com.rajnibhatia.smartbabysitting.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final ParentProfileRepository parentRepository;
    private final BabysitterProfileRepository sitterRepository;

    public ReviewDTO leaveReview(CreateReviewRequest req) {

        Booking booking = bookingRepository.findById(req.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        ParentProfile parent = parentRepository.findById(req.getParentId())
                .orElseThrow(() -> new RuntimeException("Parent not found"));

        BabysitterProfile sitter = sitterRepository.findById(req.getBabysitterId())
                .orElseThrow(() -> new RuntimeException("Sitter not found"));

        Review review = Review.builder()
                .booking(booking)
                .parent(parent)
                .babysitter(sitter)
                .rating(req.getRating())
                .comment(req.getComment())
                .build();

        reviewRepository.save(review);

        ReviewDTO dto = new ReviewDTO();
        dto.setId(review.getId());
        dto.setBookingId(booking.getId());
        dto.setParentId(parent.getId());
        dto.setBabysitterId(sitter.getId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        return dto;
    }

        // Backwards-compatible methods expected by controllers
        public ReviewDTO createReview(CreateReviewRequest req) {
                return leaveReview(req);
        }

        public ReviewDTO getReviewById(Long id) {
                Review r = reviewRepository.findById(id).orElseThrow(() -> new RuntimeException("Review not found"));
                ReviewDTO dto = new ReviewDTO();
                dto.setId(r.getId());
                dto.setBookingId(r.getBooking().getId());
                dto.setParentId(r.getParent().getId());
                dto.setBabysitterId(r.getBabysitter().getId());
                dto.setRating(r.getRating());
                dto.setComment(r.getComment());
                return dto;
        }

        public java.util.List<ReviewDTO> getReviewsForBabysitter(Long babysitterId) {
                java.util.List<ReviewDTO> out = new java.util.ArrayList<>();
                for (Review r : reviewRepository.findAll()) {
                        if (r.getBabysitter() != null && r.getBabysitter().getId().equals(babysitterId)) out.add(getReviewById(r.getId()));
                }
                return out;
        }

        public java.util.List<ReviewDTO> getReviewsByParent(Long parentId) {
                java.util.List<ReviewDTO> out = new java.util.ArrayList<>();
                for (Review r : reviewRepository.findAll()) {
                        if (r.getParent() != null && r.getParent().getId().equals(parentId)) out.add(getReviewById(r.getId()));
                }
                return out;
        }

        public java.util.List<ReviewDTO> getAllReviews() {
                java.util.List<ReviewDTO> out = new java.util.ArrayList<>();
                for (Review r : reviewRepository.findAll()) out.add(getReviewById(r.getId()));
                return out;
        }
}

