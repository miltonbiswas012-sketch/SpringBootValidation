package org.validationdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.validationdemo.entity.LoginEntity;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<LoginEntity, Integer> {

    //Optional<Customer> fetchByUsername(String name);

    Optional<LoginEntity> findByUsername(String username);
}
