package kh.edu.istad.restfulapim1.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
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
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;
    @Column(nullable = false, length = 100)
    private String fullName;
    private String email;
    @Column(nullable = false)
    private String password;

}
