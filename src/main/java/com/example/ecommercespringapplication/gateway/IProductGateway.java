package com.example.ecommercespringapplication.gateway;
import com.example.ecommercespringapplication.dto.ProductDTO;



public interface IProductGateway {

    ProductDTO getProductById(Long id) throws Exception;
}
