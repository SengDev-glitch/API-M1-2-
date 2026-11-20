package kh.edu.istad.restfulapim1.dto;

public record AddUserRequest(
        String name,
        String fullName,
        String email,
        String password
) {

}
