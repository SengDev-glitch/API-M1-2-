package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface UserRepository extends JpaRepository<User, UUID> {

    //DQM
    boolean existsByName(String name);

    Optional<User> findByName(String name);

    //prefix
    List<User> findByFullNameStartsWithIgnoreCase(String fullName);


    //infix
    List<User> findByFullNameContainingIgnoreCase(String fullName);
}
