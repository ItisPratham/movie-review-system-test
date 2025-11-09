package com.example.movie_review_system.dto.request;

import com.example.movie_review_system.model.movieEnums.Genre;
import com.example.movie_review_system.model.movieEnums.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
@AllArgsConstructor
public class CreateMovieRequest {
    private final String name;
    private final int duration;
    private Genre genre;
    private Language language;
    private int releaseYear;
}
