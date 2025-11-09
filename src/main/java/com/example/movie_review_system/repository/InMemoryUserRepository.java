package com.example.movie_review_system.repository;

import com.example.movie_review_system.exception.UserNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.Review;
import com.example.movie_review_system.model.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public class InMemoryUserRepository implements IUserRepository {

    private final Map<Integer, User> users = new HashMap<>();


    @Override
    public void createUser(User user) {
        users.put(user.getId(), user);
    }

    @Override
    public User getAUser(int id) throws UserNotFoundException {
        if(users.containsKey(id)){
            return users.get(id);
        }
        throw new UserNotFoundException(String.format("id %d not found", id));
    }

    @Override
    public List<User> getAllUsers() {
        return (List<User>) users.values();
    }

    @Override
    public void updateUser(User user) throws UserNotFoundException {
        users.put(user.getId(), user);
    }

    @Override
    public void addAReview(int userId, Review review) throws UserNotFoundException {
        User user = getAUser(userId);
        user.addReview(review);
    }

    @Override
    public void removeAReview(int userId, Review review) throws UserNotFoundException {
        User user = getAUser(userId);
        user.deleteReview(review);
    }

    @Override
    public void addToWatchList(Movie movie, User user) {
        user.getWatchList().add(movie);
    }

    @Override
    public void removeFromWatchlist(Movie movie, User user) {
        user.getWatchList().remove(movie);
    }
}
