package com.example.movie_review_system.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Data
@Entity
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private final int id;
    private final String name;
    private final String dob;
    private final Gender gender;
}

// 17:36:37	insert into Actor(1, '2005', M, 'Pratham')	Error Code: 1064. You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near '1, '2005', M, 'Pratham')' at line 1	0.00084 sec