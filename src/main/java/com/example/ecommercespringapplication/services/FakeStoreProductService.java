package com.example.ecommercespringapplication.services;

import com.example.ecommercespringapplication.dto.ProductDTO;
import com.example.ecommercespringapplication.dto.ProductWithCategoryDTO;
import com.example.ecommercespringapplication.gateway.IProductGateway;
import org.springframework.stereotype.Service;

@Service
public class FakeStoreProductService implements IProductService {
    private final IProductGateway productGateway;
    public FakeStoreProductService(IProductGateway productGateway) {
        this.productGateway = productGateway;
    }
    @Override
  public    ProductDTO getProductById(Long id) throws Exception{
        return productGateway.getProductById(id);

    }
 public ProductDTO createProduct(ProductDTO dto){
        return null;
 }
   public ProductWithCategoryDTO getProductWithCategoryById(Long id) throws Exception{
        return null;
    }

}
