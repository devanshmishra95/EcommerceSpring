package com.example.ecommercespringapplication.services;

import com.example.ecommercespringapplication.dto.ProductDTO;
import com.example.ecommercespringapplication.dto.ProductWithCategoryDTO;
import com.example.ecommercespringapplication.entity.Category;
import com.example.ecommercespringapplication.entity.Product;
import com.example.ecommercespringapplication.mappers.ProductMapper;
import com.example.ecommercespringapplication.repository.CategoryRepository;
import com.example.ecommercespringapplication.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements IProductService {

    private final ProductRepository repo;
    private final CategoryRepository categoryRepository ;

    public ProductService(ProductRepository repo,CategoryRepository categoryRepository) {//isme ham repository layer lenge
        this.repo = repo;
        this.categoryRepository = categoryRepository;
    }

    @Override
     public ProductDTO getProductById(Long id) throws Exception{
        return repo.findById(id)
        //now when you get the response from the repository layer now for the service layer to basically understanded
        //and pass it forward it needs to be dto not a entity but repository layer give the entity now you are going
        //to do mapping
                .map(ProductMapper::todto)//iski help se jo bhi response repository layer dengi usse dto me convert kar denga or jab ham map used karenge to ham directly likh sakte h nahi to hamme parameter pass karne honge
        .orElseThrow(() -> new Exception("Product not found"));//jab koi id nahi milenga
    }

    @Override
   public ProductDTO createProduct(ProductDTO dto) throws Exception{
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() ->new Exception("category not found"));//JAB KOI PRODUCT ID ME H NAHI OR HAM DAAL RHE TO YE LIMIT CROSS KARDENGA

       Product saved= repo.save(ProductMapper.toEntity(dto,category));//AB YE ENTITY ME CONVERT KARDENGA
        return ProductMapper.todto(saved);//ye response back kar rhe ham jo ki firse dto me convert ho jayega

    }


    @Override
   public  ProductWithCategoryDTO getProductWithCategoryById(Long id) throws Exception{
        Product product=repo.findById(id)
                .orElseThrow(() -> new Exception("Product not found"));
        return ProductMapper.toProductWithCategoryDTO(product);

    }

}
