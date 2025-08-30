package com.example.ecommercespringapplication.mappers;

import com.example.ecommercespringapplication.dto.ProductDTO;
import com.example.ecommercespringapplication.dto.ProductWithCategoryDTO;
import com.example.ecommercespringapplication.entity.Category;
import com.example.ecommercespringapplication.entity.Product;

public class ProductMapper {//in this we contain two mapper entities se dto or dto se entities
    public static ProductDTO todto(Product product) {//we paas entity parameter here
        return ProductDTO.builder()
                .id(product.getId())
                .image(product.getImage())
                .color(product.getColor())
                .price(product.getPrice())
                .description(product.getDescription())
                .discount(product.getDiscount())
                .model(product.getModel())
                .title(product.getTitle())
                .brand(product.getBrand())
                .categoryId(product.getCategory().getId())//ye hamne apni entity se fetch karliya category bala part product bali entity se
                .popular(product.isPopular())
                .build();
    }
    public static Product toEntity(ProductDTO dto, Category category) {//bracket me bo likhrahe jisko ham convert karrhe ex product dto ko ham entity me convert karrhe to andar productdto upar bale me product tha kyoki bo entity to dto h
       return Product.builder()
               //id ko isliye nahi likha kyoki ye autogenerate ho jata h
               .image(dto.getImage())
               .color(dto.getColor())
               .price(dto.getPrice())
               .description(dto.getDescription())
               .discount(dto.getDiscount())
               .model(dto.getModel())
               .title(dto.getTitle())
               .category(category)
               .brand(dto.getBrand())
               .popular(dto.isPopular())


               .build();
    }
    public static ProductWithCategoryDTO toProductWithCategoryDTO(Product product ) {
        return ProductWithCategoryDTO.builder()
                .id(product.getId())
                .image(product.getImage())
                .color(product.getColor())
                .price(product.getPrice())
                .description(product.getDescription())
                .discount(product.getDiscount())
                .model(product.getModel())
                .title(product.getTitle())
                .brand(product.getBrand())
                .categoryId(product.getCategory().getId())//ye hamne apni entity se fetch karliya category bala part product bali entity se
                .popular(product.isPopular())
                .category(CategoryMapper.toDTO(product.getCategory()))//kyoki hamme product ke saath category bhi chahiye isliye aesa kiya

                .build();
    }
}
