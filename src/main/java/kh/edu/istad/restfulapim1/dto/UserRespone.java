package kh.edu.istad.restfulapim1.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UserRespone(
        UUID id,
        String name
) {

}
