package com.example.ecommercespringapplication.gateway;

import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.dto.FakeStoreProductResponseDTO;
import com.example.ecommercespringapplication.dto.ProductDTO;
import com.example.ecommercespringapplication.gateway.api.FakeStoreProductApi;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class FakeStoreProductGateway implements IProductGateway {

    private final FakeStoreProductApi fakeStoreProductApi;

    public FakeStoreProductGateway(FakeStoreProductApi fakeStoreProductApi) {
        this.fakeStoreProductApi = fakeStoreProductApi;//constructor injection ke liye ham retrofit used karte h
    }

    @Override
  public   ProductDTO getProductById(Long id) throws Exception {
        FakeStoreProductResponseDTO response = this.fakeStoreProductApi.getFakeProduct(id).execute().body();
        if (response == null) {
            throw new IOException("Failed to get fake categories");
        }

        ProductDTO product = response.getProduct();
        CategoryDTO categoryDTO = CategoryDTO.builder()
                .name(product.getTitle())
                .build();
      return product;

    }
}