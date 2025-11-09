package com.example.movie_review_system.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Slf4j
@RequestMapping("/home")
public class HomeController {
    @GetMapping
    public ResponseEntity<String> sayHello(){
        return ResponseEntity.ok("Hello");
    }
    @GetMapping("/{id}")
    public ResponseEntity<String> sayHello(@PathVariable("id") int id){
        log.info("{}", id);
        return ResponseEntity.ok("Hello " + id);
    }
}
