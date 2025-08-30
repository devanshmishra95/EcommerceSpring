package com.example.ecommercespringapplication.services;
import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.dto.ProductWithCategoryDTO;
import com.example.ecommercespringapplication.gateway.ICategoryGateway;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
@Service
public class FakeStoreCategoryService implements ICategoryService {

    private final ICategoryGateway categoryGateway;

    public FakeStoreCategoryService(ICategoryGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }
    @Override

    public List<CategoryDTO> getAllCategories() throws IOException {
    return this.categoryGateway.getAllCategories();
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO dto) {
        return null;
    }

    ProductWithCategoryDTO getProductWithCategoryById(Long id) throws Exception{
        return null;
    }

}
