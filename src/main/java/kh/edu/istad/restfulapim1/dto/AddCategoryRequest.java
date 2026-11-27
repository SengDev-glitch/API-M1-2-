package kh.edu.istad.restfulapim1.dto;

import lombok.Builder;

@Builder
public record AddCategoryRequest(
        String categoryName,
        String categoryIcon
) {
}
