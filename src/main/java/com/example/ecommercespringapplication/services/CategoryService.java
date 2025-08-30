package com.example.ecommercespringapplication.services;

import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.repository.CategoryRepository;
import com.example.ecommercespringapplication.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public  class CategoryService implements ICategoryService {
    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        return List.of();
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO dto) {
        return null;
    }
}
