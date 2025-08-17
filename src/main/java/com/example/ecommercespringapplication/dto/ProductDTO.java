package com.example.ecommercespringapplication.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductDTO {
	private String image;
	private String color;
	private int price;
	private String description;
	private int discount;
	private String model;
	private long id;
	private String title;
	private Long categoryId;//kyoki join ke bakt ye number se denote hoga//or kyoki jab ham response back aayege to
	//repository layer ke baad ham sirf dto samagh payege isliye ham dto me bhi changes karrhe
	private String brand;
	private boolean popular;
}
