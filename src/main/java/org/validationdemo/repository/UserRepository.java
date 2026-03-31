package org.validationdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.validationdemo.dto.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUserId(int id);

    @Query("Select u FROM User u where u.name = :userName and u.email = :email")
    User findByUserName(@Param("userName") String userName, @Param("email") String email);

}
