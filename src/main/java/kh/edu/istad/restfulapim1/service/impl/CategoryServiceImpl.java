package kh.edu.istad.restfulapim1.service.impl;

import kh.edu.istad.restfulapim1.dto.AddCategoryRequest;
import kh.edu.istad.restfulapim1.dto.CategoryResponse;
import kh.edu.istad.restfulapim1.dto.MessageResponse;
import kh.edu.istad.restfulapim1.exception.ResourceNotFoundException;
import kh.edu.istad.restfulapim1.model.Category;
import kh.edu.istad.restfulapim1.repository.CategoryRepository;
import kh.edu.istad.restfulapim1.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponse create(AddCategoryRequest request) {
        Category category = new Category();
        category.setCategoryName(request.categoryName());
        category.setCategoryIcon(request.categoryIcon());

        Category saved = categoryRepository.save(category);
        log.info("Created category with id {}", saved.getCategoryId());

        return toResponse(saved);
    }

    @Override
    public List<CategoryResponse> getCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        return categoryRepository
                .findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category with id " + id + " not found"));
    }


    @Override
    public MessageResponse deleteCategoryById(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category with id " + id + " not found");
        }
        categoryRepository.deleteById(id);
        log.info("Deleted category with id {}", id);

        return new MessageResponse("Category with id " + id + " deleted successfully");
    }

    private CategoryResponse toResponse(Category category) {
        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .categoryName(category.getCategoryName())
                .categoryIcon(category.getCategoryIcon())
                .build();
    }
}