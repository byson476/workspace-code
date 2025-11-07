package com.itwill.jpa.relation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import jakarta.transaction.Transactional;

@SpringBootTest
public class CategoryRepositoryTest {

	@DisplayName("1.카테고리+제품들저장")
	@Test
	@Transactional
	@Rollback(false)
	void categoryWithProductsSave() {
		/*************** [CascadeType.PERSIST] **************/

		/*
		 * 연관관계설정[OWNER 테이블이 아닌경우]
		 * Category-->Product
		 * Product-->Category
		 */

	}

	@DisplayName("2.카테고리+제품들 읽기")
	@Test
	@Transactional
	@Rollback(false)
	void categoryWithProductsRead() {

	}

	@DisplayName("3.카테고리+제품들  삭제")
	@Test
	@Transactional
	@Rollback(false)
	void categoryWithProductsDelete() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이삭제[CascadeType.REMOVE]------");

	}

	@DisplayName("4.카테고리만삭제 제품은  FK null")
	@Test
	@Transactional
	@Rollback(false)
	void categoryDelete() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이안삭제[CascadeType.REMOVE]------");

	}

}
