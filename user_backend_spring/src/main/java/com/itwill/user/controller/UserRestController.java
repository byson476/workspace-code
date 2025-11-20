package com.itwill.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.itwill.user.UserService;
import com.itwill.user.dto.UserDto;
import com.itwill.user.exception.ExistedUserException;
import com.itwill.user.exception.UnauthorizedUserException;
import com.itwill.user.exception.UserNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;

/*
POST 	/user/login 			- login  user 
GET 	/user/login 			- check  user 
GET   	/user/logout			- logout user 
POST 	/user 					- create user 
PUT 	/user/{userId} 			- modify user by {userId}
GET 	/user/{userId} 			- GETs the details of the user with {userId}
DELETE 	/user/{userId} 			- Delete the user with {userId} 
*/

@RestController
@RequestMapping("/user")
public class UserRestController {
	
	private final UserService userService;

	public UserRestController(UserService userService){
		this.userService=userService;
	}


	@Operation(summary = "회원가입")
	@PostMapping
	public ResponseEntity<Response> user_write_action(@RequestBody UserDto userDto)
			throws ExistedUserException, Exception {
		userService.create(userDto);
		Response response = new Response();
		response.setStatus(ResponseStatusCode.CREATED_USER);
		response.setMessage(ResponseMessage.CREATED_USER);	
		response.setData(userDto);
			
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@Operation(summary = "회원로그인")
	@PostMapping("/login")
	public ResponseEntity<Response> user_login_action(
			@RequestParam(name = "userId") String userId, @RequestParam(name = "password") String password,
			HttpSession session)
			throws Exception {

		Response response = new Response();

		ResponseEntity<Response> responseEntity = new ResponseEntity<Response>(response, HttpStatus.OK);
		return responseEntity;
	}

	@Operation(summary = "회원로그아웃")

	@GetMapping("/logout")
	public ResponseEntity<Response> user_logout_action(HttpSession session) throws Exception {

		Response response = new Response();

		ResponseEntity<Response> responseEntity = new ResponseEntity<Response>(response, HttpStatus.OK);
		return responseEntity;
	}

	@Operation(summary = "회원정보보기")
	@GetMapping("/{userId}")
	public ResponseEntity<Response> user_view(@PathVariable("userId") String userId, HttpSession session)
			throws Exception, UnauthorizedUserException {

		Response response = new Response();

		ResponseEntity<Response> responseEntity = new ResponseEntity<Response>(response, HttpStatus.OK);
		return responseEntity;
	}

	@Operation(summary = "회원수정")
	@PutMapping("/{userId}")
	public ResponseEntity<Response> user_modify_action(@PathVariable("userId") String userId,
			@RequestBody UserDto userDto,
			HttpSession session)
			throws Exception {

		Response response = new Response();

		ResponseEntity<Response> responseEntity = new ResponseEntity<Response>(response, HttpStatus.OK);
		return responseEntity;
	}

	@Operation(summary = "회원탈퇴")
	@DeleteMapping("/{userId}")
	public ResponseEntity<Response> user_remove_action(@PathVariable("userId") String userId, HttpSession session)
			throws Exception {

		Response response = new Response();
		ResponseEntity<Response> responseEntity = new ResponseEntity<Response>(response, HttpStatus.OK);
		return responseEntity;
	}

	@Operation(summary = "회원로그인여부체크")
	@GetMapping("/login")
	public ResponseEntity<Response> user_login_check(HttpSession session)
			throws Exception, UserNotFoundException {
		Response response = new Response();

		ResponseEntity<Response> responseEntity = new ResponseEntity<Response>(response, HttpStatus.OK);
		return responseEntity;
	}

}
