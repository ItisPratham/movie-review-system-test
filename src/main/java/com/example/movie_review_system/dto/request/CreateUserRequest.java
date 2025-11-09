package com.example.movie_review_system.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

@Data
@Builder
@AllArgsConstructor
public class CreateUserRequest {
    private final String name;
    private final String email;
    private final String phoneNumber;
}
