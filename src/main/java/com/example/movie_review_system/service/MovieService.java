package com.example.movie_review_system.service;

import com.example.movie_review_system.dto.request.CreateMovieRequest;
import com.example.movie_review_system.dto.request.UpdateMovieRequest;
import com.example.movie_review_system.exception.MovieNotFoundException;
import com.example.movie_review_system.model.Movie;
import com.example.movie_review_system.model.movieEnums.Genre;
import com.example.movie_review_system.model.movieEnums.Language;
import com.example.movie_review_system.repository.IMovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final IMovieRepository movieRepository;

    public Movie createMovie(final CreateMovieRequest createMovieRequest){
        final Movie movie = new Movie(createMovieRequest.getName(), createMovieRequest.getDuration());
        return movieRepository.save(movie);

    }

    public Movie getAMovie(final int movieId) throws MovieNotFoundException{
        return movieRepository.findById(movieId).orElseThrow(() -> new MovieNotFoundException(""));
    }

    public List<Movie> getMovies(String genre, String language, String year, String rating){

        //TODO: custom jpa function
        List<Movie> allMovies = movieRepository.findAll();
        List<Movie> filteredMovies = new ArrayList<>();

        for (Movie movie : allMovies) {
            if ((genre == null || Genre.valueOf(genre) == movie.getGenre()) &&
                    (language == null || Language.valueOf(language) == movie.getLanguage()) &&
                    (year == null || year.equals(String.valueOf(movie.getReleaseYear()))) &&
                    (rating == null || movie.getRating() > Double.parseDouble(rating))) {
                filteredMovies.add(movie);
            }
        }
        return filteredMovies;
    }

    public Movie updateMovie(final int movieId, UpdateMovieRequest updateMovieRequest) throws MovieNotFoundException {
        final Movie movie = getAMovie(movieId);


        if (updateMovieRequest.getPosterLink() != null)
            movie.setPosterLink(updateMovieRequest.getPosterLink());
        if (updateMovieRequest.getTrailerLink() != null)
            movie.setTrailerLink(updateMovieRequest.getTrailerLink());
        if (updateMovieRequest.getGenre() != null)
            movie.setGenre(updateMovieRequest.getGenre());
        if (updateMovieRequest.getLanguage() != null)
            movie.setLanguage(updateMovieRequest.getLanguage());
        if (updateMovieRequest.getReleaseYear() != null)
            movie.setReleaseYear(updateMovieRequest.getReleaseYear());

        return movieRepository.save(movie);

    }
}
