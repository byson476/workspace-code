package com.itwill.jpa.entity;

import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor

@Entity(name = "User")
@Table(name = "userinfo")
@DynamicUpdate
public class User {
	@Id
	@Column(name = "userid")
	private String userId;
	@Column(length = 200, nullable = false)
	private String password;
	private String name;
	@Column(unique = true, nullable = false)
	private String email;

	@Override
	public String toString() {
		return "User [userId=" + userId + ", password=" + password + ", name=" + name + ", email=" + email + "]";
	}

}
