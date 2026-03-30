package com.basics.basics.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.basics.basics.model.Customer;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);
    List<Customer> findByName(String name);
    List<Customer> findByNameContaining(String keyword);
}