package com.expensetracker.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.expensetracker.Dto.GetCategoryDetails;
import com.expensetracker.Entity.Category;
import com.expensetracker.Exceptions.UserNotFoundException;
import com.expensetracker.Repository.CategoryRepository;
import com.expensetracker.Utils.ValidationUtil;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository; 

    // Add Category
    public Boolean categoryDetails(GetCategoryDetails request, Long userId){

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        ValidationUtil.validateFields(request.getName(), "Category Name");
        ValidationUtil.validateFields(request.getType(), "Category Type");
        
        Category category = new Category();
        category.setName(request.getName());
        category.setType(request.getType());
        category.setUserId(userId);
        category.setCreatedAt(LocalDateTime.now());
        categoryRepository.save(category);

        return true;
    }

    // Get Category
    public List<Category> getCategoryDetails(Long userId){

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        return categoryRepository.findAllByUserIdAndIsActiveTrue(userId);
    }


    // Update Category
    public Boolean updateCategory(GetCategoryDetails request, Long userId){
        
        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Optional<Category> existingCategory = categoryRepository.findByIdAndUserIdAndIsActiveTrue(request.getId(), userId);

        if (existingCategory.isPresent()) {
               
            ValidationUtil.validateFields(request.getName(), "Category Name");
            ValidationUtil.validateFields(request.getType(), "Category Type");
        
            Category category = existingCategory.get();

            category.setName(request.getName());
            category.setType(request.getType());
            categoryRepository.save(category);
            
            return true;
        }
        
        return false;
    }


    // Delete Category
    public Boolean deleteCategory(Long id, Long userId){

        if (userId == null) {
            throw new UserNotFoundException("User is Not Found!");
        }

        Optional<Category> existingCategory = categoryRepository.findByIdAndUserIdAndIsActiveTrue(id, userId);

        if (existingCategory.isPresent()) {
            
            Category category = existingCategory.get();
            category.setIsActive(false);
            categoryRepository.save(category);
            return true;
        }

        return true;
    }


}
