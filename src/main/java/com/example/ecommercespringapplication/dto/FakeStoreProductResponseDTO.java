package com.example.ecommercespringapplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class FakeStoreProductResponseDTO{
	private ProductDTO product;
	private String message;
	private String status;


}
