package com.example.movie_review_system.exception;

public class ReviewNotFoundException extends Exception{
    public ReviewNotFoundException(final String e) {
        super(e);
    }

    public ReviewNotFoundException(final String e, final Throwable cause) {
        super(e, cause);
    }
}
