package com.itwill.security.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itwill.security.user.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByUserId(String userId);
}
