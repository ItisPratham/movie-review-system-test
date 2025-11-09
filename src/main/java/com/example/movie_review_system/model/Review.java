package com.example.movie_review_system.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

@Data
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "movie_id", foreignKey = @ForeignKey(name = "fk_review_movie"))
    private Movie movie;

    @ManyToOne
    @JoinColumn(name = "user_id", foreignKey = @ForeignKey(name = "fk_review_user"))
    private User user;

    private String content;
    private int rating;

    public Review(int rating, String content, User user, Movie movie) {
        this.rating = rating;
        this.content = content;
        this.user = user;
        this.movie = movie;
    }
}
