package com.itwill.security.user.service;

import java.util.Optional;

import com.itwill.security.user.entity.User;

public interface UserService {

	public Optional<User> findByUserid(String userId) ;

	public User createUser(User user);
}
