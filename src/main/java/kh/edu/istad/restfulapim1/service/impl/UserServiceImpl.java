package kh.edu.istad.restfulapim1.service.impl;


import kh.edu.istad.restfulapim1.dto.AddUserRequest;
import kh.edu.istad.restfulapim1.dto.UpdateUserRequest;
import kh.edu.istad.restfulapim1.dto.UserRespone;
import kh.edu.istad.restfulapim1.mapper.UserMapper;
import kh.edu.istad.restfulapim1.model.User;
import kh.edu.istad.restfulapim1.repository.UserRepository;
import kh.edu.istad.restfulapim1.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private  final UserRepository userRepository;
    private final UserMapper userMapper;



    @Override
    public void deleteById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found"
                 ));
        userRepository.delete(user);

        
    }

    @Override
    public UserRespone create(AddUserRequest addUserRequest){

        if(userRepository.existsByName(addUserRequest.name())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        userRepository.findByName(addUserRequest.name())
                .ifPresent((user -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
                }));

        User user = userMapper.mapUserCreateRequestToUser(addUserRequest);
        User savedUser = userRepository.save(user);

        log.info("After save user id {}",user.getId());
        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Autowired
    public List<UserRespone> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserRespone updateById(UUID id, UpdateUserRequest updateUserRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        userMapper.mapUpdateUserRequestToUser(updateUserRequest, user);

        userRepository.save(user);
        return userMapper.mapUserToUserResponse(user);
    }

    @Override
    public UserRespone getUserById(UUID id) {
        return userRepository.findById(id)

                .map(user -> UserRespone.builder()
                        .id(user .getId())
                        .name(user.getName())
                        .build())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found"));

    }



}
