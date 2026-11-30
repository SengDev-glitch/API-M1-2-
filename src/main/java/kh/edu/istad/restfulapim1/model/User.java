package kh.edu.istad.restfulapim1.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "m1_users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;
    @Column(nullable = false, length = 100)
    private String fullName;
    private String email;
    @Column(nullable = false)
    private String password;



    @OneToOne(mappedBy = "user")
    private Customer customer;
}
