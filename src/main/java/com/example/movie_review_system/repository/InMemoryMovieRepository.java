package com.example.movie_review_system.repository;

import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.Review;
import com.example.movie_review_system.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Repository
//public class InMemoryMovieRepository implements IMovieRepository{
//
//    private final List<Movie> movies = new ArrayList<>();
//
//    @Override
//    public void createMovie(Movie movie) {
//        movies.add(movie);
//    }
//
//    @Override
//    public Movie getAMovie(int id) {
//        for(Movie movie : movies){
//            if(movie.getId() == id){
//                return movie;
//            }
//        }
//        return null;
//    }
//
//
//    public Optional<Movie> getAMovieOptional(int id) {
//        for(Movie movie : movies){
//            if(movie.getId() == id){
//                return Optional.of(movie);
//            }
//        }
//        return Optional.empty(); //
//    }
//
//    @Override
//    public List<Movie> getAllMovies() {
//        return movies;
//    }
//
//    @Override
//    public void addReview(int movieId, Review review) throws MovieNotFoundException{
//        Movie movie = getAMovie(movieId);
//        movie.addReview(review);
//    }
//
//    @Override
//    public void removeReview(int movieId, Review review) throws MovieNotFoundException {
//        Movie movie = getAMovie(movieId);
//        movie.deleteReview(review);
//    }
//}
