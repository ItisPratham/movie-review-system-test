package com.example.movie_review_system.model;

import com.example.movie_review_system.model.movieEnums.Genre;
import com.example.movie_review_system.model.movieEnums.Language;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private final String name;
    private double rating;
    private final int duration;
    @Column(name = "poster_link")
    private String posterLink;
    @Column(name = "trailer_link")
    private String trailerLink;
    @ManyToMany
    @JoinTable(inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private final List<Actor> actorList = new ArrayList<>();
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private final List<Review> reviewList = new ArrayList<>();
    private Genre genre;
    private Language language;
    @Column(name = "release_year")
    private int releaseYear;

    @Builder
    public Movie(String name, int duration) {
        this.rating = 0;
        this.name = name;
        this.duration = duration;
        this.posterLink = "";
        this.trailerLink = "";
    }

    public void addReview(Review review){
        this.reviewList.add(review);
        this.rating = ((rating * reviewList.size()-1) + review.getRating())/reviewList.size();
    }

    public void deleteReview(Review review){
        this.reviewList.remove(review);
        this.rating = ((rating * reviewList.size()+1) - review.getRating())/reviewList.size();
    }
}