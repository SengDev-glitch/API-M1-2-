package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;


    // start writing unitest
    @Test
    void findByFullNameStartsWith(){
        String search = "kS";
        List<User> users = userRepository.findByFullNameStartsWithIgnoreCase(search);
        users.forEach(user ->{
            IO.println("Found user: " + user.getFullName());
            IO.println("-----------------------------");
        });
    }
    @Test
    void findByFullNameContaining(){
        String search = "k";
        List<User> users = userRepository.findByFullNameContainingIgnoreCase(search);
        users.forEach(user ->{
            IO.println("Found user: " + user.getFullName());
            IO.println("-----------------------------");
        });
    }




}
