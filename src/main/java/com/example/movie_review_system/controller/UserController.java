package com.example.movie_review_system.controller;

import com.example.movie_review_system.dto.request.CreateUserRequest;
import com.example.movie_review_system.dto.request.UpdateUserRequest;
import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.exception.UserNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.Review;
import com.example.movie_review_system.model.User;
import com.example.movie_review_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<User> getAUser(@PathVariable("userId") int userId){
        try {
            final User user = userService.getAUser(userId);
            return ResponseEntity.ok(user);
        } catch (final UserNotFoundException e){
            return ResponseEntity.status(404).body(null);
        } catch (final Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }

    //create
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest createUserRequest){
        final User user = userService.createUser(createUserRequest);
        return ResponseEntity.ok(user);
    }

    //update
    @PatchMapping("/{userId}")//path
    public ResponseEntity<User> updateUser(@PathVariable("userId") int userId,
                                             @RequestBody UpdateUserRequest updateUserRequest){
        try {
            final User user = userService.updateAUser(userId, updateUserRequest);
            return ResponseEntity.ok(user);
        }
        catch (final UserNotFoundException e){
            return ResponseEntity.status(404).body(null);
        }
        catch (final Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }

    //add to watchlist
    @PatchMapping("/{userId}/watchlist/add/{movieId}")
    public ResponseEntity<User> addMovieToWatchList(@PathVariable("userId") int userId, @PathVariable("movieId") int movieId){
        try {
            final User user = userService.addMovieToWatchList(userId, movieId);
            return ResponseEntity.ok(user);
        }
        catch (final UserNotFoundException | MovieNotFoundException e){
            return ResponseEntity.status(404).body(null);
        }
        catch (final Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }

    //remove to watchlist
    @PatchMapping("/{userId}/watchlist/remove/{movieId}")
    public ResponseEntity<User> removeMovieFromWatchList(@PathVariable("userId") int userId, @PathVariable("movieId") int movieId){
        try {
            final User user = userService.removeMovieFromWatchList(userId, movieId);
            return ResponseEntity.ok(user);
        }
        catch (final UserNotFoundException | MovieNotFoundException e){
            return ResponseEntity.status(404).body(null);
        }
        catch (final Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }

    //get all movies from watchlist
    @GetMapping("/{userId}/watchlist")
    public ResponseEntity<List<Movie>> getWatchList(@PathVariable("userId") int userId){
        try {
            return ResponseEntity.ok(userService.getAUser(userId).getWatchList());
        }
        catch (UserNotFoundException e) {
            return ResponseEntity.status(404).body(null);
        }
        catch (final Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
}
