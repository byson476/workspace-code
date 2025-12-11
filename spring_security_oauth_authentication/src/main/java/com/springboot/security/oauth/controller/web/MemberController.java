package com.springboot.security.oauth.controller.web;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import io.swagger.v3.oas.annotations.Operation;

@Controller
public class MemberController {

   @GetMapping(value={"/","/login"})
   public String index(){
        return "member/login";
    }
    //@GetMapping("/login")
    @RequestMapping(value = {"/login"},params = "error",method = {RequestMethod.GET, RequestMethod.POST})
    public String loginForm(){
        return "member/login";
    }
    
	@Operation(summary = "폼 로그인 (x-www-form-urlencoded)")
	@PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public void loginSimple(
			@RequestParam(name="username") String username,
			@RequestParam(name="password") String password
		  ) {
	}
    @GetMapping("/join")
    public String joinForm(){
        return "member/join";
    }

    @GetMapping("/joinOk")
    public String joinOk(){
        return "member/joinOk";
    }

    @GetMapping("/findPassword")
    public String findPassword(){
        return "member/findPassword";
    }

    @GetMapping("/findPasswordEmailSend")
    public String findPasswordEmailSend(){
        return "member/findPasswordEmailSend";
    }
}
