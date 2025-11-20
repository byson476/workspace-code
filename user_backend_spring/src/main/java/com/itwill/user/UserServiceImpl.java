package com.itwill.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itwill.user.dto.UserDto;
import com.itwill.user.entity.User;
import com.itwill.user.exception.ExistedUserException;
import com.itwill.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepository;
	/*
	 * 회원가입
	 */
	@Override
	public int create(UserDto userDto) throws ExistedUserException {
		if(userRepository.existsById(userDto.getUserId())){
			throw new ExistedUserException(userDto.getUserId()+" 는 이미존재하는 아이디입니다.");
		}
		User savedUserEntity = userRepository.save(User.toEntity(userDto));
		return 0;
	}

	/*
	 * 회원로그인
	 * 아이디존재안함 --> throw UserNotFoundException
	 * 패쓰워드 불일치--> throw PasswordMismatchException
	 * 로그인성공(세션)
	 */
	@Override
	public int login(String userId, String password){
		return 0;
	}

	/*
	 * 회원상세보기
	 */
	@Override
	public UserDto findUser(String userId) throws Exception {
		
		return null;
	}

	/*
	 * 회원수정
	 */
	@Override
	public int update(UserDto userDto) throws Exception {
		
		return 0;
	}

	/*
	 * 회원탈퇴
	 */
	@Override
	public int remove(String userId) throws Exception {


		return 0;
	}

	/*
	 * 아이디중복체크
	 */
	@Override
	public boolean isDuplicateId(String userId) throws Exception {
		return true;
	}

	@Override
	public List<UserDto> findUserList() throws Exception {
		
		return null;
	}
}
