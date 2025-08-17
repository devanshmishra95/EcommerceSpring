package com.example.ecommercespringapplication.gateway;

import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.dto.FakeStoreCategoryResponseDTO;
import com.example.ecommercespringapplication.gateway.api.FakeStoreCategoryApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.List;

import java.io.IOException;

@Component
public class FakeStoreCategoryGateway implements ICategoryGateway{

    private final FakeStoreCategoryApi fakeStoreCategoryApi;//isme me api ki paas karege
    public FakeStoreCategoryGateway(FakeStoreCategoryApi fakeStoreCategoryApi) {
        this.fakeStoreCategoryApi = fakeStoreCategoryApi;
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        //make the http request to the fakestore api to fetch all categories
        FakeStoreCategoryResponseDTO response =
                this.fakeStoreCategoryApi.getAllFakeCategories().execute().body();

        if (response == null) {
            throw new IOException("Failed to get fake categories");
        }

        return response.getCategories().stream()
                .map(category -> CategoryDTO.builder().name(category).build())
                .toList();
    }

}
