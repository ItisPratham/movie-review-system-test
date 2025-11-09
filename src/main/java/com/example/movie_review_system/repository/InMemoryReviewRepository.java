package com.example.movie_review_system.repository;

import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.exception.ReviewNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.Review;
import org.springframework.stereotype.Repository;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//@Repository
//public class InMemoryReviewRepository implements IReviewRepository{
//
//    private final Map<Integer, Review> reviews = new HashMap<>();

//    @Override
//    public void createReview(Review review) {
//        reviews.put(review.getId(), review);
//    }
//
//    @Override
//    public Review getAReview(int reviewId) throws ReviewNotFoundException {
//        if(reviews.containsKey(reviewId)){
//            return reviews.get(reviewId);
//        }
//        throw new ReviewNotFoundException(String.format("No review of id %d found.", reviewId));
//    }
//
//    @Override
//    public List<Review> getMovieReviews(int movieId) {
//        final List<Review> reviewList = new ArrayList<>();
//        for(Review review : reviews.values()){
//            if(review.getMovieId() == movieId)
//                reviewList.add(review);
//        }
//        return reviewList;
//    }
//
//    @Override
//    public void updateReview(Review review) {
//        reviews.put(review.getId(), review);
//    }
//
//    @Override
//    public void deleteReview(Review review){
//        reviews.remove(review.getId(), review);
//    }
//}
