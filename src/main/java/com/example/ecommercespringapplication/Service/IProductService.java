package com.example.ecommercespringapplication.Service;
import com.example.ecommercespringapplication.dto.ProductDTO;
import com.example.ecommercespringapplication.dto.ProductWithCategoryDTO;
;

public interface IProductService {
    ProductDTO getProductById(Long id) throws Exception;
    ProductDTO createProduct(ProductDTO dto);
    ProductWithCategoryDTO getProductWithCategoryById(Long id) throws Exception;
}
