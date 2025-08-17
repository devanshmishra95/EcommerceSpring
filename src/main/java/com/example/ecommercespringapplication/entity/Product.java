package com.example.ecommercespringapplication.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product extends BaseEntity {
    private String image;
    private String color;
    private int price;
    private String description;
    private int discount;
    private String model;

    private String title;

    private String brand;
    private boolean popular;
    //one product or multiple product associated to a single category object
    @ManyToOne
    @JoinColumn(  name="category_ID",nullable=false)
    private Category category;

}
