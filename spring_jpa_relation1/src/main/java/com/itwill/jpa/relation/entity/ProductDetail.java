package com.itwill.jpa.relation.entity;

import java.util.Date;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class ProductDetail {
	@Id
	@SequenceGenerator(name="product_detail_seq",allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "product_detail_seq")
	private Long id;
	private String description;

	@CreationTimestamp//JPA에서 생성시간 자동입력
	@ColumnDefault("sysdate")
	private Date createdAt;
	@UpdateTimestamp//JPA에서 수정시간자동입력
	@ColumnDefault("sysdate")
	private Date updatedAt;


	/***
	 * PRODUCT_DETAIL:PRODUCT*****
	 * 1(PRODUCT_DETAIL):1(PRODUCT)
	 * OWNER TABLE
	 */
	@OneToOne
	@JoinColumn(name = "product_id",nullable = false)
	 private Product product;

}
