package com.example.movie_review_system.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Builder
@RequiredArgsConstructor
public class CreateReviewRequest {
    private final int movieId;
    private final int userId;
    private final int rating;
}
