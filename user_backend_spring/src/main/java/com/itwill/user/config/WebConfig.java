package com.itwill.user.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.itwill.user.controller.interceptor.AuthLoginAnnotationInterceptor;
import com.itwill.user.controller.interceptor.AuthLoginInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {
	/*
	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/**")
				.allowedOrigins("*")
				.allowedMethods("*")
				.allowedHeaders("*")
				.maxAge(3600);
	}*/
	/*
	 * 인터셉터등록
	 */
	@Override
	public void addInterceptors(InterceptorRegistry registry) {

		/*
		POST 	/user/login 			- 로그인
		GET 	/user 			        - 회원리스트 
		GET 	/user/login 			- 로그인체크 
		GET   	/user/logout			- 로그아웃
		POST 	/user 					- 회원가입
		PUT 	/user/{userId} 			- 회원수정
		GET 	/user/{userId} 			- 회원정보보기
		DELETE 	/user/{userId} 			- Delete the user with {userId} 
		*/
		/*******AuthLoginInterceptor*************************/
		AuthLoginInterceptor authLoginInterceptor=new AuthLoginInterceptor();
		registry.addInterceptor(authLoginInterceptor)
		.addPathPatterns("/user/**")
		.excludePathPatterns("/user/login","/user");
		
		/*******AuthLoginAnnotationInterceptor*************************
		AuthLoginAnnotationInterceptor authLoginAnnotationInterceptor=
				new AuthLoginAnnotationInterceptor();
		registry.addInterceptor(authLoginAnnotationInterceptor)
		.addPathPatterns("/**")
		.excludePathPatterns("/css/**")
		.excludePathPatterns("/js/**")
		.excludePathPatterns("/image/**");
		*/
	}
}
