package com.itwill.security.user.service;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itwill.security.user.dto.UserDto;
import com.itwill.security.user.entity.User;
import com.itwill.security.user.entity.UserAuthority;
import com.itwill.security.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	/*
	public UserDto findByUserid(String userId) {
		return UserDto.toDto(userRepository.findByUserId(userId).get());
	}
	*/
	@Override
	public UserDto findByUserid(String userId) {
		// Optional.get() 그대로 쓰면 NPE 나니까 map 으로 한 번 감싸주는게 안전
		/*
		return userRepository.findByUserId(userId)
				.map(UserDto::toDto)
				.orElse(null); // orElseThrow(...) 로 예외 던지도록 바꿔도 됨
		*/		
		Optional<User> optionalUser= userRepository.findByUserId(userId);
		User userEntity=null;
		if(optionalUser.isPresent()){
			userEntity=optionalUser.get();
		}
		return UserDto.toDto(userEntity);

		
	}
	
	public User findByUserid2(String userId) {
		return userRepository.findByUserId(userId).get();
	}
	@Override
	public UserDto createUser(UserDto userDto) {

		// 1. DTO → Entity 변환 (User.toEntity 안에서 authorities 도 같이 변환됨)
		User userEnitity = User.toEntity(userDto);

		// 2. 권한이 하나도 없으면 ROLE_USER 기본 권한 추가
		if (userEnitity.getAuthorities() == null || userEnitity.getAuthorities().isEmpty()) {
			UserAuthority defaultAuth = UserAuthority.builder()
					.authority("ROLE_USER")
					.build();

			// 연관관계 편의 메서드 사용 (User.addAuthority)
			userEnitity.addAuthority(defaultAuth);
		}

		// 3. 저장
		User savedUser = userRepository.save(userEnitity);

		// 4. 저장된 엔티티를 다시 DTO 로 변환해서 반환
		return UserDto.toDto(savedUser);
	}

}
