package org.validationdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.validationdemo.dto.Customer;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    //Optional<Customer> fetchByUsername(String name);

    Optional<Customer> findByUsername(String username);
}
