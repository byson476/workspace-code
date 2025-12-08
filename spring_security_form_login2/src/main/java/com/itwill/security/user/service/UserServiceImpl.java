package com.itwill.security.user.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itwill.security.user.dto.UserDto;
import com.itwill.security.user.entity.User;
import com.itwill.security.user.entity.UserAuthority;
import com.itwill.security.user.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;

	

	public UserDto findByUserid(String userId) {
		return UserDto.toDto(userRepository.findByUserid(userId).get());
	}

	public UserDto createUser(UserDto userDto) {
        // 권한이 없으면 ROLE_USER 자동 추가
        if (userDto.getAuthorities() == null || userDto.getAuthorities().isEmpty()) {
            UserAuthority auth = UserAuthority.builder()
                    .authority("ROLE_USER")
                    .user(userDto)
                    .build();

            userDto.addAuthority(auth);
        }
		return userRepository.save(user);
	}

	
}
