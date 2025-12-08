package com.itwill.security.user.service;

import com.itwill.security.user.dto.UserDto;

public interface UserService {

	public UserDto findByUserid(String userId) ;

	public UserDto createUser(UserDto userDto);
}
