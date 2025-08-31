package com.userservice.model;

import lombok.Data;

@Data
public class Rating {
    private Long id;
    private float rating;
    private String about;
    private Long userId;
}
