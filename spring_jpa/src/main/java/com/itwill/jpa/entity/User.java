package com.itwill.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity(name="User")
@Table(name="USERINFO")
public class User {
	@Id
	@Column(name="userid")
	private String userId;
	@Column(length = 200,nullable = false)
	private String password;

	private String name;
	@Column(unique = true,nullable = false)
	private String email;
}
