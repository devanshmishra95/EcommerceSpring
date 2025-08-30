package com.example.ecommercespringapplication.services;
import com.example.ecommercespringapplication.dto.CategoryDTO;

import java.util.List;
import java.io.IOException;

public interface ICategoryService  {
    List<CategoryDTO> getAllCategories()throws IOException;
    CategoryDTO  createCategory(CategoryDTO dto);
}
