package com.springboot.security.oauth.domain.entity;

import com.springboot.security.oauth.domain.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "member_id")
	private Long id;

	private String nickname;

	private String email;

	private String password;

	@Enumerated(EnumType.STRING)
	private Role role = Role.ROLE_USER;

	private String provider;

	@Builder(builderClassName = "JoinForm", builderMethodName = "JoinForm")
	public Member(String nickname, String email, String password) {
		this.nickname = nickname;
		this.email = email;
		this.password = password;
	}
	/*
	1. 실제 생성되는 Builder 코드 구조 (직접 전개)

	>> Lombok이 자동으로 다음과 같은 코드를 만들어줌:

	public static class JoinForm {
		private String nickname;
		private String email;
		private String password;

		JoinForm() {}

		public JoinForm nickname(String nickname) {
			this.nickname = nickname;
			return this;
		}

		public JoinForm email(String email) {
			this.email = email;
			return this;
		}

		public JoinForm password(String password) {
			this.password = password;
			return this;
		}

		public Member build() {
			return new Member(nickname, email, password);
		}
	}
		
	그리고 Member 클래스 안에 다음 추가:
	
	public static JoinForm JoinForm() {
		return new JoinForm();
	}

	7. 사용 예시 (실제 서비스 코드 가정)
	
	일반 회원가입 시:
	
	Member newMember = Member.JoinForm()
        .nickname("guard")
        .email("guard@test.com")
        .password(passwordEncoder.encode("1234"))
        .build();


	*/
	@Builder(builderClassName = "JoinOAuth2", builderMethodName = "JoinOAuth2")
	public Member(String nickname, String email, String password, String provider) {
		this.nickname = nickname;
		this.email = email;
		this.password = password;
		this.provider = provider;
	}



	// 테스트용
	public Member(String email, String nickname) {
		this.nickname = nickname;
		this.email = email;
	}

	public void changeNickname(String updateNickname) {
		this.nickname = updateNickname;
	}

	public void changePassword(String newPassword) {
		this.password = newPassword;
	}

}
