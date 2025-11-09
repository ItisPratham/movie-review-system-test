package com.example.movie_review_system.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Builder
@RequiredArgsConstructor
public class UpdateReviewRequest {
    private final String content;
    private final int rating;
}
