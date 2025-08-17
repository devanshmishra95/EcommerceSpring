package com.example.ecommercespringapplication.CategoryController;
import com.example.ecommercespringapplication.Service.FakeStoreCategoryService;
import com.example.ecommercespringapplication.Service.ICategoryService;
import com.example.ecommercespringapplication.dto.CategoryDTO;
import com.example.ecommercespringapplication.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.ok;
import java.util.List;
import java.io.IOException;  // ✅ Required for IOException



@RestController  // Is class ko REST controller banata hai, jisse yeh HTTP requests handle kar sake
@RequestMapping("/api/categories") // Base URL define karta hai: /api/categories
public class CategoryController {

    // Dependency Injection ke through CategoryService ka object banaya gaya hai.
    // Yeh SOLID principle ke Dependency Inversion Principle ko follow karta hai.
    private final ICategoryService categoryService;

    // Constructor-based injection (Recommended approach for better testing and immutability)
    @Autowired
    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // HTTP GET request ko handle karta hai -> /api/categories
    @GetMapping
    public ResponseEntity<List<CategoryDTO>> getAllCategories() throws IOException {

        // Service layer se sari categories ko fetch kiya jata hai.
        // Service layer business logic ke liye hoti hai, controller sirf request/response handle karta hai.
        List<CategoryDTO> response = categoryService.getAllCategories();

        // ResponseEntity ke through response bhejna best practice hai
        // jisse aap status code aur body dono control kar sakte ho.
        return ResponseEntity.ok(response); // HTTP 200 ke saath response bheja ja raha hai.
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO) throws Exception {
        return ResponseEntity.ok(categoryService.createCategory(categoryDTO));
    }
}
