package com.example.movie_review_system.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWarDeployment;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    @Column(name = "phone_number")
    private final String phoneNumber;
    @ManyToMany
    @JoinTable(name = "user_watchlist", inverseJoinColumns = @JoinColumn(name = "movie_id"))
    private final List<Movie> watchList;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private final List<Review> reviewList;

    @Builder
    public User(final String name, final String email, final String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.watchList = new ArrayList<>();
        this.reviewList = new ArrayList<>();
    }

    public void addReview(Review review) {
        this.reviewList.add(review);
    }

    public void deleteReview(Review review){
        this.reviewList.remove(review);
    }

    public List<Movie> getWatchList() {
        if(watchList.isEmpty())
            return null;
        return this.watchList;
    }
}
