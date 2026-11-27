package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.UUID;


public interface UserRepository extends JpaRepository<User, UUID> {



}
