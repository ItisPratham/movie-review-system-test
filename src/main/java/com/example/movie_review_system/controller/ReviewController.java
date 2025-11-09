//package com.example.movie_review_system.controller;
//
//import com.example.movie_review_system.dto.request.CreateReviewRequest;
//import com.example.movie_review_system.dto.request.CreateUserRequest;
//import com.example.movie_review_system.dto.request.UpdateReviewRequest;
//import com.example.movie_review_system.dto.request.UpdateUserRequest;
//import com.example.movie_review_system.exception.MovieNotFoundException;
//import com.example.movie_review_system.exception.ReviewNotFoundException;
//import com.example.movie_review_system.exception.UserNotFoundException;
//import com.example.movie_review_system.model.Review;
//import com.example.movie_review_system.model.User;
//import com.example.movie_review_system.service.ReviewService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/review")
//@RequiredArgsConstructor
//public class ReviewController {
//
//    private final ReviewService reviewService;
//
//    //get
////    @GetMapping("/allReviews/{movieId}")
////    public ResponseEntity<List<Review>> movieReviews(@PathVariable("movieId") int movieId){
////       try {
////           return ResponseEntity.ok(reviewService.getMovieReviews(movieId)); //although it can be null if no reviews are present.
////       }
////       catch (final MovieNotFoundException e){
////           return ResponseEntity.status(404).body(null);
////       }
////       catch (final Exception e){
////           return ResponseEntity.status(500).body(null);
////       }
////    }
//
//    @GetMapping("/{reviewId}")
//    public ResponseEntity<Review> getAReview(@PathVariable("reviewId") int reviewId){
//        try {
//            return ResponseEntity.ok(reviewService.getAReview(reviewId));
//        }
//        catch (final ReviewNotFoundException e){
//            return ResponseEntity.status(404).body(null);
//        }
//        catch (final Exception e){
//            return ResponseEntity.status(500).body(null);
//        }
//    }
//
//    //create
//    @PostMapping
//    public ResponseEntity<Review> createReview(@RequestBody CreateReviewRequest createReviewRequest){
//        final Review review;
//        try {
//            review = reviewService.createReview(createReviewRequest);
//        } catch (MovieNotFoundException | UserNotFoundException e) {
//            return ResponseEntity.status(404).body(null);
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body(null);
//        }
//        return ResponseEntity.ok(review);
//    }
//
//    //delete
//    @DeleteMapping("/delete/{reviewId}")
//    public ResponseEntity<String> deleteReview(@PathVariable("reviewId") int reviewId){
//        try {
//            reviewService.deleteAReview(reviewId);
//        }
//        catch (final ReviewNotFoundException e){
//            return ResponseEntity.status(404).body(null);
//        }
//        catch (final Exception e){
//            return ResponseEntity.status(500).body(null);
//        }
//        return ResponseEntity.ok("Review deleted successfully");
//    }
//
//    //update
//    @PatchMapping("{reviewId}")
//    public ResponseEntity<Review> updateReview(@PathVariable("reviewId") int reviewId, @RequestBody UpdateReviewRequest updateReviewRequest){
//        try {
//            return ResponseEntity.ok(reviewService.updateAReview(reviewId, updateReviewRequest));
//        }
//        catch (final ReviewNotFoundException e){
//            return ResponseEntity.status(404).body(null);
//        }
//        catch (final Exception e){
//            return ResponseEntity.status(500).body(null);
//        }
//    }
//}
