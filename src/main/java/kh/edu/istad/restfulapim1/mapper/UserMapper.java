package kh.edu.istad.restfulapim1.mapper;


import kh.edu.istad.restfulapim1.dto.AddUserRequest;
import kh.edu.istad.restfulapim1.dto.UpdateUserRequest;
import kh.edu.istad.restfulapim1.dto.UserRespone;
import kh.edu.istad.restfulapim1.model.User;
import org.mapstruct.*;

@Mapper(componentModel =  "spring")
public interface UserMapper {


    //write mapping logic
    //Source Type = userEntity
    //Target =
    UserRespone mapUserToUserResponse(User user);
    User mapUserCreateRequestToUser(AddUserRequest  addUserRequest);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUpdateUserRequestToUser(UpdateUserRequest updateUserRequest, @MappingTarget User user);

}
