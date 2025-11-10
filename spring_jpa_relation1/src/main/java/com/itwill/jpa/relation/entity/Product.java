package com.itwill.jpa.relation.entity;

import java.util.Date;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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
@DynamicInsert
@DynamicUpdate
@Entity
public class Product {
	@Id
	@SequenceGenerator(name="product_seq",initialValue = 1,allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "product_seq")
	private Long id;
	private String name;
	private Integer price;
	@ColumnDefault(value = "0")
	private Integer stock;
	@CreationTimestamp//JPA에서 생성시간 자동입력
	@ColumnDefault("sysdate")
	private Date createdAt;
	@UpdateTimestamp//JPA에서 수정시간자동입력
	@ColumnDefault("sysdate")
	private Date updatedAt;

	/***
	 * PRODUCT:CATEGORY*****
	 * N(PRODUCT):1(CATEGORY)
	 * OWNER TABLE(o)
	 */
	@ManyToOne(cascade = CascadeType.PERSIST,fetch = FetchType.LAZY)
	private Category category;
	/***
	 * PRODUCT:PROVIDER*****
	 * N(PRODUCT):1(PROVIDER)
	 * OWNER TABLE(o)
	 */
	@ManyToOne
	private Provider provider;
	/***
	 * PRODUCT:PRODUCT_DETAIL*****
	 * 1(PRODUCT):1(PRODUCT_DETAIL)
	 * OWNER TABLE(X)
	 *
	 * @OneToOne 양방향 매핑에서 연관관계의 주인이 아닌 쪽에서 조회하게 되면
	 *           프록시 객체를 생성할 수 없기 때문에 지연 로딩으로 설정해도
	 *           즉시 로딩으로 동작하게 된다.
	 */
	@OneToOne(mappedBy = "product",cascade = {CascadeType.PERSIST,CascadeType.REMOVE},fetch = FetchType.LAZY)
	private ProductDetail productDetail;
}