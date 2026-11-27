package kh.edu.istad.restfulapim1.init;


import jakarta.annotation.PostConstruct;
import kh.edu.istad.restfulapim1.model.User;
import kh.edu.istad.restfulapim1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitialization {
    private final UserRepository userRepository;

    @PostConstruct
    void init() {
        if(userRepository.count() == 0){
            User user = new User();
            user.setName("Ram");
            user.setPassword("168");
            user.setFullName("Ramayana");
            user.setEmail("ram@gmai.com");

            userRepository.save(user);
        }
    }

}
