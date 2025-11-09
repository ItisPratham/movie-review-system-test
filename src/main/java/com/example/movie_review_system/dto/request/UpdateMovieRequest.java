package com.example.movie_review_system.dto.request;

import com.example.movie_review_system.model.movieEnums.Genre;
import com.example.movie_review_system.model.movieEnums.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class UpdateMovieRequest {
    private final String posterLink;
    private final String trailerLink;
    private Genre genre;
    private Language language;
    private Integer releaseYear;
}
