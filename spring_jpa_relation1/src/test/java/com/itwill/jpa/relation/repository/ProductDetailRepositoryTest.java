package com.itwill.jpa.relation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import jakarta.transaction.Transactional;

@SpringBootTest
public class ProductDetailRepositoryTest {

	@DisplayName("1.재품상세+제품저장")
	@Test
	@Transactional
	@Rollback(false)
	void productDetailWithProductSave() {

		/*
		 * 연관관계설정(OWNER)
		 * ProductDetail에 Product set
		 */

	}

	@DisplayName("2.제품상세+제품읽기")
	@Test
	@Transactional
	@Rollback(false)
	void productDetailWithProductRead() {

	}

}
