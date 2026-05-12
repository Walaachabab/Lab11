package com.udemycourse.springboot.lab11.Service;


import com.udemycourse.springboot.lab11.Api.ApiException;
import com.udemycourse.springboot.lab11.Model.Category;
import com.udemycourse.springboot.lab11.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    // GET
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // ADD
    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    // UPDATE
    public void updateCategory(Integer categoryId, Category category) {

        Category oldCategory = categoryRepository.findCategoryByCategoryId(categoryId);

        if (oldCategory == null) {
            throw new ApiException("Category not found");
        }

        oldCategory.setName(category.getName());

        categoryRepository.save(oldCategory);
    }

    // DELETE
    public void deleteCategory(Integer categoryId) {

        Category category = categoryRepository.findCategoryByCategoryId(categoryId);

        if (category == null) {
            throw new ApiException("Category not found");
        }

        categoryRepository.delete(category);
    }
}
