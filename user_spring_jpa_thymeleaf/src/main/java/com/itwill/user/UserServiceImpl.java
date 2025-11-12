package com.itwill.user;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itwill.user.dto.UserDto;
import com.itwill.user.entity.User;
import com.itwill.user.repository.UserRepository;

/*
 * - 회원관리 업무(비즈니스로직,예외처리,트랜젝션,보안,로깅)을 수행하는 클래스
 * - 웹컴포넌트(서블릿,JSP)에서 직접접근(메쏘드호출)하는 클래스(객체)
 * - Dao를 이용해서 데이타베이스를 조작작업(CRUD)하는 클래스
 */
@Service

public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	/*
	 * 회원가입
	 */
	@Override
	public int create(UserDto userDto)throws Exception{
		/*
		 * -1:아이디중복
		 *  1:회원가입성공
		 */
		if(userRepository.countByUserId(userDto.getUserId())==1) {
			//아이디중복
			return -1;
		}else {
			//아이디안중복
			//회원가입
			userRepository.save(User.toEntity(userDto));
			return 1;
		}
	}
	/*
	 * 회원로그인
	 *  0:아이디존재안함
	 * 	1:패쓰워드 불일치
	 * 	2:로그인성공(세션)
	 */
	@Override
	public int login(String userId,String password) throws Exception{
		int result=-1;
		//1.아이디존재여부
		Optional<User> optionalUser = userRepository.findById(userId);
		if(optionalUser.isEmpty()){
			result=0;
		}else {
			User user=optionalUser.get();
			//아이디존재함
			if(user.getPassword().equals(password)) {
				//패쓰워드일치
				result=2;
			}else {
				//패쓰워드불일치
				result=1;
			}
		}
		
		return result;
	}
	/*
	 * 회원상세보기
	 */
	@Override
	public UserDto findUser(String userId)throws Exception{
		return UserDto.toDto(userRepository.findById(userId).get());
	}
	/*
	 * 회원수정
	 */
	@Override
	public int update(UserDto userDto)throws Exception{
		userRepository.save(User.toEntity(userDto));
		return 0;
	}
	
	/*
	 * 회원탈퇴
	 */
	@Override
	public int remove(String userId)throws Exception{
		userRepository.deleteById(userId);
		return 0;
	}
	
}


















