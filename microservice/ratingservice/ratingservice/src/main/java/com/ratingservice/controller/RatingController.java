package com.ratingservice.controller;

import com.ratingservice.model.Rating;
import com.ratingservice.service.RatingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rating")
@AllArgsConstructor
public class RatingController {
    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<?> createRating(@RequestBody Rating rating){
        return new ResponseEntity<>(ratingService.createRating(rating), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAllRating(){
        return new ResponseEntity<>(ratingService.getAllRating(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRatingById(@PathVariable Long id){
        return new ResponseEntity<>(ratingService.getRatingById(id),HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<?> getRatingByUserId(@PathVariable Long id){
        return new ResponseEntity<>(ratingService.getRatingByUserId(id),HttpStatus.OK);
    }
}
