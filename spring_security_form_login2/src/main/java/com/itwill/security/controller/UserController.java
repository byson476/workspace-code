package com.itwill.security.controller;

import java.security.Principal;

import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.itwill.security.user.dto.UserDto;
import com.itwill.security.user.entity.User;
import com.itwill.security.user.service.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;

/*
@PreAuthorize("hasRole('USER')")
@PreAuthorize("hasAuthority('ROLE_USER')")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN')" or hasAnyAuthority('ROLE_USER')")
*/
@Controller
public class UserController {

    private final UserServiceImpl userServiceImpl;

    UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

	@GetMapping(value = { "/", "/index" })
	public String main(Authentication authentication, Principal principal) {
		System.out.println(authentication);
		System.out.println(principal);
		return "index";
	}

	@GetMapping("/login-form")
	public String loginForm(@RequestParam(value = "error", required = false) String error,
			@RequestParam(value = "message", required = false) String message,
			Model model) {

		if (error != null) {
			model.addAttribute("message", message);
		}
		return "/login-form";
	}
	
	@Operation(summary = "폼 로그인 (x-www-form-urlencoded)")
	@PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public void loginSimple(
			@RequestParam(name="username") String username,
			@RequestParam(name="password") String password,
		   @RequestParam(name = "_csrf", required = false) String csrfToken) {
	}

	@GetMapping("/access-denied")
	public String accessDenied() {
		return "access-denied";
	}

	@GetMapping("/user-page")
	public String userPage(HttpSession session, Authentication authentication) {
		System.out.println(">>>>" + authentication);
		System.out.println(">>>>>>>>>" +
				((SecurityContextImpl) session.getAttribute("SPRING_SECURITY_CONTEXT")).getAuthentication());
		System.out.println(SecurityContextHolder.getContext().getAuthentication());
		return "user-page";
	}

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
	@ResponseBody
	@GetMapping("/users/{userId}")
	public UserDto findByUserId(@PathVariable(name = "userId") String userId) {
		return userServiceImpl.findByUserid(userId);
	}
	@ResponseBody
	@GetMapping("/users2/{userId}")
	public User findByUserId2(@PathVariable(name = "userId") String userId) {
		return userServiceImpl.findByUserid2(userId);
	}
}
