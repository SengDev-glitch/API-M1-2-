package kh.edu.istad.restfulapim1.service.impl;

import ch.qos.logback.classic.Logger;
import kh.edu.istad.restfulapim1.dto.AddUserRequest;
import kh.edu.istad.restfulapim1.dto.UserRespone;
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

    @Override
    public void deleteById(UUID id) {

    }



    @Override
    public UserRespone create(AddUserRequest addUserRequest){
        User user = new User();
        user.setName(addUserRequest.name());
        user.setFullName(addUserRequest.fullName());
        user.setEmail(addUserRequest.email());
        user.setPassword(addUserRequest.password());

        User savedUser = userRepository.save(user);

        log.info("After save user id {}",user.getId());
        return UserRespone.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .build();
    }

    @Autowired
    public List<UserRespone> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> UserRespone.builder().id(user.getId()).name(user.getName()).build())
                .toList();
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
