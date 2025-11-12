package com.itwill.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.itwill.user.UserService;
import com.itwill.user.dto.UserDto;
import com.itwill.user.entity.User;

import jakarta.servlet.http.HttpSession;
/*
/user_main
/user_write_form
/user_login_form
/user_write_action
/user_login_action
/user_logout_action
/user_view
/user_modify_form
/user_modify_action
/user_remove_action
 */
@Controller
public class UserController {
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String user_welcome() {
		return "redirect:user_main";
	}
	@GetMapping("/user_main")
	public String user_main() {
		return "user_main";
	}
	@GetMapping("/user_write_form")
	public String user_write_form() {
		return "user_write_form";
	}
	
	
	@PostMapping("/user_write_action")
	public String user_write_action(@ModelAttribute UserDto userDto,RedirectAttributes redirectAttributes) throws Exception{
		int result=userService.create(userDto);
		if(result == -1) {
			String msg=userDto.getUserId()+ " 는 이미존재하는 아이디입니다.";
			redirectAttributes.addFlashAttribute("msg", msg);
			redirectAttributes.addFlashAttribute("fuser", userDto);
			return "redirect:user_write_form";
		}
		return "forward:user_login_action";
	}
	
	@GetMapping("/user_login_form")
	public String user_login_form() {
		return "user_login_form";
	}
	
	@PostMapping("/user_login_action")
	public String user_login_action(@ModelAttribute UserDto userDto,
									HttpSession session,
									RedirectAttributes redirectAttributes) throws Exception{
		int result=userService.login(userDto.getUserId(), userDto.getPassword());
		if(result==0) {
			//0.아이디존재안함
			String msg1=userDto.getUserId()+" 는 존재하지않는 아이디입니다.";
			redirectAttributes.addFlashAttribute("msg1", msg1);
			redirectAttributes.addFlashAttribute("fuser", userDto);
			return "redirect:user_login_form";
		}else if(result==1) {
			//1:패쓰워드 불일치
			String msg2="패쓰워드가 일치하지않습니다.";
			redirectAttributes.addFlashAttribute("msg2", msg2);
			redirectAttributes.addFlashAttribute("fuser", userDto);
			return "redirect:user_login_form";
		}else if(result==2) {
			//2:로그인성공(세션)
			session.setAttribute("sUserId", userDto.getUserId());
			return "redirect:user_main";
			
		}else {
			throw new Exception("로그인실패");
		}
	}
	
	@GetMapping("/user_logout_action")
	public String user_logout_action(HttpSession session) {
		/*****login check******/
		String sUserId=(String)session.getAttribute("sUserId");
		if(sUserId==null) {
			return "redirect:user_main";
		}
		/**********************/
		session.invalidate();
		return "redirect:user_main";
		
	}
	@GetMapping("/user_view")
	public String user_view(HttpSession session,Model model) throws Exception{
		/*****login check******/
		String sUserId=(String)session.getAttribute("sUserId");
		if(sUserId==null) {
			return "redirect:user_main";
		}
		/**********************/
		UserDto loginUserDto=userService.findUser(sUserId);
		model.addAttribute("loginUser", loginUserDto);
		return "user_view";
	}
	@PostMapping("/user_modify_form")
	public String user_modfify_form(HttpSession session,Model model) throws Exception{
		/*****login check******/
		String sUserId=(String)session.getAttribute("sUserId");
		if(sUserId==null) {
			return "redirect:user_main";
		}
		/**********************/
		UserDto loginUserDto=userService.findUser(sUserId);
		model.addAttribute("loginUser", loginUserDto);
		return "user_modify_form";
	}
	
	@PostMapping("/user_modify_action")
	public String user_modify_action(@ModelAttribute UserDto userDto,HttpSession session) throws Exception{
		/*****login check******/
		String sUserId=(String)session.getAttribute("sUserId");
		if(sUserId==null) {
			return "redirect:user_main";
		}
		/**********************/
		//user.setUserId(sUserId);
		System.out.println(">>>>>>>>>>>>>>>>>>>"+userDto);
		userService.update(userDto);
		return "redirect:user_view";
	}
	@PostMapping("/user_remove_action")
	public String user_remove_action(HttpSession session) throws Exception{
		/*****login check******/
		String sUserId=(String)session.getAttribute("sUserId");
		if(sUserId==null) {
			return "redirect:user_main";
		}
		/**********************/
		userService.remove(sUserId);
		session.invalidate();
		return "redirect:user_main";
	}
	
	
	@GetMapping(value = {"/user_write_action","/user_login_action"})
	public String user_get() {
		return "redirect:user_main";
	}
	
	/*******************@ExceptionHandler*******************/
	//@ExceptionHandler(Exception.class)
	public String user_exception_handler(Exception e) {
		e.printStackTrace();
		return "user_error";
	}
	
}















