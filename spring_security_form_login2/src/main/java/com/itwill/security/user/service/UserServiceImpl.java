package com.itwill.security.user.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itwill.security.user.entity.User;
import com.itwill.security.user.entity.UserAuthority;
import com.itwill.security.user.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;

	

	public Optional<User> findByUserid(String userId) {
		return userRepository.findByUserid(userId);
	}

	public User createUser(User user) {
        // 권한이 없으면 ROLE_USER 자동 추가
        if (user.getAuthorities() == null || user.getAuthorities().isEmpty()) {
            UserAuthority auth = UserAuthority.builder()
                    .authority("ROLE_USER")
                    .user(user)
                    .build();

            user.addAuthority(auth);
        }
		return userRepository.save(user);
	}

	
}
