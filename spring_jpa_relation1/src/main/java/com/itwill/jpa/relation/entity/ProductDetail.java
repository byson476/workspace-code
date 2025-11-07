package com.itwill.jpa.relation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductDetail {
	@Id
	private Long id;
	private String description;
	/***
	 * PRODUCT_DETAIL:PRODUCT*****
	 * 1(PRODUCT_DETAIL):1(PRODUCT)
	 * OWNER TABLE
	 */

}
