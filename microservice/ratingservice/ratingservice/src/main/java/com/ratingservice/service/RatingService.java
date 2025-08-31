package com.ratingservice.service;

import com.ratingservice.model.Rating;

import java.util.List;

public interface RatingService {
    Rating createRating(Rating rating);
    List<Rating> getAllRating();
    Rating getRatingById(Long id);
    List<Rating> getRatingByUserId(Long id);
}
