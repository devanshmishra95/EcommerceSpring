package com.example.ecommercespringapplication.CategoryController;

import com.example.ecommercespringapplication.Service.IProductService;
import com.example.ecommercespringapplication.dto.ProductDTO;
import com.example.ecommercespringapplication.dto.ProductWithCategoryDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")

public class ProductController {
    private final IProductService productService;
    public ProductController(IProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO>  getProductById(@PathVariable long id)throws Exception {//pathvariable ki help se ye wired ho jati h id se ho hamne pas ki h
        ProductDTO result= this.productService.getProductById(id);
        return  ResponseEntity.ok(result);
    }
    @PostMapping
    public  ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO)throws Exception {
        return ResponseEntity.ok(productService.createProduct(productDTO));
    }
    @GetMapping("/{id}/details")
    public ResponseEntity<ProductWithCategoryDTO> getProductWithCategory(@PathVariable long id) throws Exception {
        ProductWithCategoryDTO dto = productService .getProductWithCategory(id);
        return ResponseEntity.ok(dto);
    }


}
