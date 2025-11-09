package com.example.movie_review_system.repository;

import com.example.movie_review_system.exception.ReviewNotFoundException;
import com.example.movie_review_system.exception.UserNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.Review;
import com.example.movie_review_system.model.User;

import java.util.List;

public interface IUserRepository {

    void createUser(User user);
    User getAUser(int id) throws UserNotFoundException;
    List<User> getAllUsers();
    void updateUser(User user) throws UserNotFoundException;
    void addAReview(int userId, Review review) throws UserNotFoundException;
    void removeAReview(int userId, Review review) throws UserNotFoundException;
    void addToWatchList(Movie movie, User user);
    void removeFromWatchlist(Movie movie, User user);
}
