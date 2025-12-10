package com.itwill.security.controller;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
/*
@PreAuthorize("hasRole('USER')")
@PreAuthorize("hasAnyAuthority('ROLE_USER')")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')" or hasAnyAuthority('ROLE_USER')")
*/

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;


@Controller
public class UserController {

	@GetMapping(value = { "/", "/index" })
	public String main(Authentication authentication, Principal principal) {
		System.out.println(authentication);
		System.out.println(principal);
		return "index";
	}
	@Operation(summary = "스프링시큐리티로그인(x-www-form-urlencoded)")
	@PostMapping("/login")
	public String login(@RequestParam(name="username") String username,@RequestParam(name="password") String password){
		
		
		return "";
	}
	


	@GetMapping("/login-form")
	public String loginForm(@RequestParam(value = "error", required = false) String error,
			@RequestParam(value = "message", required = false) String message,
			Model model) {

		if (error != null) {
			model.addAttribute("message", "아이디나 패스워드가 올바르지 않습니다.");
		}
		return "login-form";
	}

	@GetMapping("/access-denied")
	public String accessDenied() {
		return "access-denied";
	}


	@PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_ADMIN')")
	@GetMapping("/user-page")
	public String userPage(HttpSession session) {
		System.out.println(">>>>>>>>>" +
				((SecurityContextImpl) session.getAttribute("SPRING_SECURITY_CONTEXT")).getAuthentication());
		System.out.println(">>>>>>>>" + SecurityContextHolder.getContext().getAuthentication());
		return "user-page";
	}


	@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
	@GetMapping("/admin-page")
	public String adminPage() {
		return "admin-page";
	}

	@ResponseBody
	@GetMapping("/context")
	public SecurityContext securitycontext() {
		return SecurityContextHolder.getContext();
	}

	@ResponseBody
	@GetMapping("/authentication")
	public Authentication authentication() {
		return SecurityContextHolder.getContext().getAuthentication();
	}

	@ResponseBody
	@GetMapping("/principle")
	public Object principle() {
		return SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	}

}
