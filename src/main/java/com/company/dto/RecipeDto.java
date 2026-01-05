package com.company.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecipeDto {

    private int id;
    private int categoryId;
    private String title;
    private String description;
    private String photo;
    private int timeRequired;
    private float rating;

}
