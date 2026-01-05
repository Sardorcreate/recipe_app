package com.company.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryDto {

    private int id;
    private String title;
    private String image;
    private boolean isMain;
}
