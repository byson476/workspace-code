package com.itwill.jpa.relation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {
	@Id
	private Long id;
	private String name;
	private Integer price;
	private Integer stock;

	/***
	 * PRODUCT:CATEGORY*****
	 * N(PRODUCT):1(CATEGORY)
	 * OWNER TABLE(o)
	 */

	/***
	 * PRODUCT:PROVIDER*****
	 * N(PRODUCT):1(PROVIDER)
	 * OWNER TABLE(o)
	 */

	/***
	 * PRODUCT:PRODUCT_DETAIL*****
	 * 1(PRODUCT):1(PRODUCT_DETAIL)
	 */

}