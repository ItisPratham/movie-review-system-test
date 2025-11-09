package com.example.movie_review_system.controller;

import com.example.movie_review_system.dto.request.CreateMovieRequest;
import com.example.movie_review_system.dto.request.UpdateMovieRequest;
import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MoviesController {

    private final MovieService movieService;

    //get all movies
    @GetMapping
    public ResponseEntity<List<Movie>> movieList(@RequestParam(value = "genre", required = false) String genre,
                                          @RequestParam(value = "language", required = false) String language,
                                          @RequestParam(value = "year", required = false) String year,
                                          @RequestParam(value = "rating", required = false) String rating
    ){
        List<Movie> movieList = movieService.getMovies(genre, language, year, rating);
        if(movieList.isEmpty()){
            return ResponseEntity.status(204).body(null);
        }
        return ResponseEntity.ok(movieList);
    }

    // get a movie
    @GetMapping("/{movieId}")
    public ResponseEntity<Movie> movieDetail(@PathVariable("movieId") int movieId){
        try{
            final Movie movie = movieService.getAMovie(movieId);
            return ResponseEntity.ok(movie);
        }
        catch (final MovieNotFoundException e){
            return ResponseEntity.status(404).body(null);
        }
        catch (final Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }

    // create a movie
    @PostMapping
    public ResponseEntity<Movie> createMovie(@RequestBody CreateMovieRequest createMovieRequest){
        final Movie movie = movieService.createMovie(createMovieRequest);
        return ResponseEntity.ok(movie);
    }

    //update a movie
    @PatchMapping
    public ResponseEntity<Movie> updateMovie(@PathVariable("movieId") int movieId, @RequestBody UpdateMovieRequest updateMovieRequest){
        try {
            return ResponseEntity.ok(movieService.updateMovie(movieId, updateMovieRequest));
        }
        catch (final MovieNotFoundException e){
            return ResponseEntity.status(404).body(null);
        }
        catch (final Exception e){
            return ResponseEntity.status(500).body(null);
        }
    }
}