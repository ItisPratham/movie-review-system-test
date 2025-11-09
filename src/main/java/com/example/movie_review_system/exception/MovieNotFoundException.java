package com.example.movie_review_system.exception;

public class MovieNotFoundException extends Exception {
    public MovieNotFoundException(final String e) {
        super(e);
    }

    public MovieNotFoundException(final String e, final Throwable cause) {
        super(e, cause);
    }
}
