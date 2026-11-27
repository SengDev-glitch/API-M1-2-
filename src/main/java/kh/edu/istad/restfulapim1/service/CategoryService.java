package kh.edu.istad.restfulapim1.service;

import kh.edu.istad.restfulapim1.dto.AddCategoryRequest;
import kh.edu.istad.restfulapim1.dto.CategoryResponse;
import kh.edu.istad.restfulapim1.dto.MessageResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse create(AddCategoryRequest request);

    List<CategoryResponse> getCategories();

    CategoryResponse getCategoryById(Integer id);

    MessageResponse deleteCategoryById(Integer id);
}