package com.itwill.jpa.relation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;

@Entity
public class ProductDetail {
	@Id
	@SequenceGenerator(name="product_detail_seq",allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "product_detail_seq")
	private Long id;
	private String description;
	/***
	 * PRODUCT_DETAIL:PRODUCT*****
	 * 1(PRODUCT_DETAIL):1(PRODUCT)
	 * OWNER TABLE
	 */
	@OneToOne
	@JoinColumn(name = "product_id",nullable = false)
	 private Product product;

}
