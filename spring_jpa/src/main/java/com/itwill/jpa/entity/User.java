package com.itwill.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity(name="User")
@Table(name="USERINFO")
public class User {
	@Id
	@Column(name="userid")
	private String userId;
	@Column(length = 200,nullable = false)
	private String password;

	private String name;
	@Column(unique = false,nullable = false)
	private String email;
	@Override
	public String toString() {
		return "User [userId=" + userId + ", password=" + password + ", name=" + name + ", email=" + email + "]\n";
	}
	
	
}
