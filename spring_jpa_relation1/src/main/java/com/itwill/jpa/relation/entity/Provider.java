package com.itwill.jpa.relation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Provider {
	@Id
	private Long id;
	private String name;
}
