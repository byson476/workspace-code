package com.itwill.jpa.relation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Category {
	@Id
	@SequenceGenerator(name="category_seq", allocationSize=1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "category_seq")
	private Long id;
	
	private String code;
	private String name;
	/***
	 * CATEGORY:PRODUCT*****
	 * 1(CATEGORY):N(PRODUCT)
	 * OWNER TABLE(x)
	 */

}
