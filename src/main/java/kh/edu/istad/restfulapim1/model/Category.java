package kh.edu.istad.restfulapim1.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "m1_categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;
    @Column(nullable = false, length = 30)
    private String categoryName;
    @Column(nullable = false, length = 225)
    private String categoryIcon;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}
