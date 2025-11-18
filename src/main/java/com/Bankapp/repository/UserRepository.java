package com.Bankapp.repository;

import com.Bankapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query("SELECT a.userId FROM User a WHERE a.email= :email")
    Optional<Long> finduserIdByEmail(@Param("email") String email);

    @Query("SELECT a.name FROM User a WHERE a.userId= :userId")
    Optional<String> findNameById(@Param("userId") Long Id);

    @Query("SELECT a FROM User a WHERE a.userId= :userId")
    Optional<User> findById(@Param("userId") Long Id);
}

