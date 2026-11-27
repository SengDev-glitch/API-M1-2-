package kh.edu.istad.restfulapim1.dto;

import lombok.Builder;

@Builder
public record CategoryResponse(
        Integer categoryId,
        String categoryName,
        String categoryIcon

) {
}
