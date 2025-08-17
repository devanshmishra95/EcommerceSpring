package com.example.ecommercespringapplication.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductWithCategoryDTO {//YE HMNE PRODUCT+CATEGORY KE LIYE BANAYA H
    private String image;
    private String color;
    private int price;
    private String description;
    private int discount;
    private String model;
    private long id;
    private String title;
    private Long categoryId;

    private String brand;
    private boolean popular;
    private CategoryDTO category;
}
