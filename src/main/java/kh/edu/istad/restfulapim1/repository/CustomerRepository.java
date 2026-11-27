package kh.edu.istad.restfulapim1.repository;

import kh.edu.istad.restfulapim1.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
