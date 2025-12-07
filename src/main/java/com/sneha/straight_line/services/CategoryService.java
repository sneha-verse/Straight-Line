package com.sneha.straight_line.services;


import com.sneha.straight_line.DTOs.CategoryRequest;
import com.sneha.straight_line.entities.Category;
import com.sneha.straight_line.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Category createCategory(String name){
        if(name==null){
            throw new RuntimeException("Category is required");
        }
        return categoryRepository.findByName(name)
                .orElseGet(()->{
                    Category newCategory = new Category();
                    newCategory.setName(name);
                    return categoryRepository.save(newCategory);
                });
    }


}
