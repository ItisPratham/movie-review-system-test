package com.example.movie_review_system.service;

import com.example.movie_review_system.dto.request.CreateMovieRequest;
import com.example.movie_review_system.dto.request.CreateReviewRequest;
import com.example.movie_review_system.dto.request.UpdateReviewRequest;
import com.example.movie_review_system.dto.request.UpdateUserRequest;
import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.exception.ReviewNotFoundException;
import com.example.movie_review_system.exception.UserNotFoundException;
import com.example.movie_review_system.model.Review;
import com.example.movie_review_system.model.User;
import com.example.movie_review_system.repository.IMovieRepository;
import com.example.movie_review_system.repository.IReviewRepository;
import com.example.movie_review_system.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ReviewService {
//    private final IReviewRepository reviewRepository;
//    private final IMovieRepository movieRepository;
//    private final IUserRepository userRepository;

//    public Review createReview(CreateReviewRequest createReviewRequest) throws MovieNotFoundException, UserNotFoundException {
//        final Review review = new Review(createReviewRequest.getMovieId(), createReviewRequest.getUserId());
//        reviewRepository.createReview(review);
//        movieRepository.addReview(createReviewRequest.getMovieId(), review);
//        userRepository.addAReview(createReviewRequest.getUserId(), review);
//        return review;
//    }
//
//    public Review getAReview(int reviewId) throws ReviewNotFoundException {
//        return reviewRepository.getAReview(reviewId);
//    }
//
//    public List<Review> getMovieReviews(int movieId) throws MovieNotFoundException{
//        movieRepository.getAMovie(movieId);
//        return reviewRepository.getMovieReviews(movieId);
//    }
//
//    public void deleteAReview(int reviewId) throws ReviewNotFoundException, UserNotFoundException, MovieNotFoundException{
//        final Review review = reviewRepository.getAReview(reviewId);
//        reviewRepository.deleteReview(review);
//        userRepository.removeAReview(review.getUserId() ,review);
//        movieRepository.removeReview(review.getMovieId(), review);
//    }
//
//    public Review updateAReview(int reviewId, UpdateReviewRequest updateReviewRequest) throws ReviewNotFoundException{
//        final Review review = reviewRepository.getAReview(reviewId);
//        if(updateReviewRequest.getContent() != null)
//            review.setContent(updateReviewRequest.getContent());
//        reviewRepository.updateReview(review);
//        return review;
//    }

}
