package com.example.ecommercespringapplication.Service;
import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.dto.ProductDTO;

import java.util.List;
import java.io.IOException;

public interface ICategoryService  {
    List<CategoryDTO> getAllCategories()throws IOException;
    CategoryDTO  createCategory(CategoryDTO dto);
}
