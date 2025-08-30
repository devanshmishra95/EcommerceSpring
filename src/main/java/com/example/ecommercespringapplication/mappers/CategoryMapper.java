package com.example.ecommercespringapplication.mappers;

import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.entity.Category;

public class CategoryMapper {
    public static CategoryDTO toDTO(Category category) {
        return CategoryDTO.builder().build();
    }
}
