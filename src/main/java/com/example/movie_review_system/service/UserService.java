package com.example.movie_review_system.service;

import com.example.movie_review_system.dto.request.CreateUserRequest;
import com.example.movie_review_system.dto.request.UpdateUserRequest;
import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.exception.UserNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.User;
import com.example.movie_review_system.repository.IMovieRepository;
import com.example.movie_review_system.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final IUserRepository userRepository;
    private final IMovieRepository movieRepository;

    public User createUser(final CreateUserRequest createUserRequest) {
        final User user = new User(createUserRequest.getName(), createUserRequest.getEmail() , createUserRequest.getPhoneNumber());
        userRepository.createUser(user);
        return user;
    }
    // add to review list method add, remove
    public User getAUser(final int userId) throws UserNotFoundException {
        return userRepository.getAUser(userId);
    }

    public User updateAUser(final int userId, UpdateUserRequest updateUserRequest) throws UserNotFoundException {
        final User user = getAUser(userId);
        if (updateUserRequest.getName() != null)
            user.setName(updateUserRequest.getName());
        if (updateUserRequest.getEmail() != null)
            user.setEmail(updateUserRequest.getEmail());
        userRepository.updateUser(user);
        return user;
    }

    public List<User> getAllUser(){
        return userRepository.getAllUsers();
    }

    public User addMovieToWatchList(final int userId, final int movieId) throws UserNotFoundException, MovieNotFoundException {
        final User user = userRepository.getAUser(userId);
        final Optional<Movie> movie = movieRepository.findById(movieId);
        userRepository.addToWatchList(movie.get(), user);
        return user;
    }

    public User removeMovieFromWatchList(final int userId, final int movieId) throws UserNotFoundException, MovieNotFoundException {
        final User user = userRepository.getAUser(userId);
        final Optional<Movie> movie = movieRepository.findById(movieId);
        userRepository.removeFromWatchlist(movie.get(), user);
        return user;
    }

}
