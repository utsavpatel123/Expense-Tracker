package com.expensetracker.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.Dto.GetCategoryDetails;
import com.expensetracker.Entity.Category;
import com.expensetracker.Service.CategoryService;
import com.expensetracker.Utils.JwtTokenValidation;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/category")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private JwtTokenValidation jwtTokenValidation;

    // Add Category
    @PostMapping("/add")
    public ResponseEntity<Boolean> categoryDetails(@Valid @RequestBody GetCategoryDetails request, @RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = categoryService.categoryDetails(request, userId);
        return ResponseEntity.ok(response);

    }

    // Get Category
    @GetMapping("/get")
    public ResponseEntity<List<Category>> getCategoryDetails(@RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        List<Category> response = categoryService.getCategoryDetails(userId);
        return ResponseEntity.ok(response);

    }

    // Update Category
    @PutMapping("/update")
    public ResponseEntity<Boolean> updateCategory(@RequestBody GetCategoryDetails request, @RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = categoryService.updateCategory(request, userId);
        return ResponseEntity.ok(response);

    }

    // Delete Category
    @DeleteMapping("/delete")
    public ResponseEntity<Boolean> deleteCategory(@RequestParam Long id, @RequestHeader("Authorization") String authHeader){

        Long userId = jwtTokenValidation.isAccessTokenValid(authHeader);
        Boolean response = categoryService.deleteCategory(id, userId);
        return ResponseEntity.ok(response);

    }





}
