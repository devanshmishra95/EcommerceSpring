package com.example.ecommercespringapplication.mappers;

import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.dto.FakeStoreCategoryResponseDTO;
import java.util.List;

public class GetAllCategoriesMapper {//in this class we introduce some static method
    public static FakeStoreCategoryResponseDTO toFakeStoreCategoryDTO(){
        return null;
    }
    public static List<CategoryDTO>toCategoryDto(FakeStoreCategoryResponseDTO  dto){
    return dto.getCategories().stream()
            .map(category -> CategoryDTO.builder()
                    .name(category)
                    .build())
            .toList();

    }

}
