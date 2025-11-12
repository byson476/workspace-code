package com.itwill.user.entity;

import com.itwill.user.dto.UserDto;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
/*
* =================================== 
* 이름 		널? 		유형
* =================================== 
* USERID 	NOT NULL VARCHAR2(100) 
* PASSWORD	NOT NULL VARCHAR2(100) 
* NAME 	NOT NULL VARCHAR2(200) 
* EMAIL 			 VARCHAR2(300)
* ===================================
*/
import lombok.NoArgsConstructor;
	
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name="user")
@Table(name="userinfo")
public class User {
	@Id
	@Column(name="userid")
	private String userId;
	private String password;
	private String name;
	private String email;
	
	public static User toEntity(UserDto userDto){
		return User.builder()
				.userId(userDto.getUserId())
				.password(userDto.getPassword())
				.name(userDto.getName())
				.email(userDto.getEmail())
				.build();
	}
	
	
	/*
	 *패쓰워드 일치여부 검사 
	 */
	public boolean isMatchPassword(String password){
		boolean isMatch=false;
		if(this.password.equals(password)){
			isMatch=true;
		}
		return isMatch;
	}
	

	


	

	
	

}







