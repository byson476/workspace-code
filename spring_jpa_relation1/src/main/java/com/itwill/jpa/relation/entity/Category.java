package com.itwill.jpa.relation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Category {
	@Id
	private Long categoryId;
	private String code;
	private String name;
	/***
	 * CATEGORY:PRODUCT*****
	 * 1(CATEGORY):N(PRODUCT)
	 * OWNER TABLE(x)
	 */

}
