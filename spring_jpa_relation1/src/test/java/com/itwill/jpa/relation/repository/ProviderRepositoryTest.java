package com.itwill.jpa.relation.repository;



import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.itwill.jpa.relation.SpringJpaRelationApplicationTests;
import com.itwill.jpa.relation.entity.Product;
import com.itwill.jpa.relation.entity.Provider;

import jakarta.transaction.Transactional;

@SpringBootTest
public class ProviderRepositoryTest extends SpringJpaRelationApplicationTests {
	@Autowired
	private ProviderRepository providerRepository;

	@DisplayName("2-1.공급자+제품들저장")
	@Test
	@Transactional
	@Rollback(false)
	void providerWithProductsSave1() {
		/********************* CascadeType.PERSIST **********************/
		Provider provider=Provider.builder().name("한빛미디어").build();
		Product product1 = 
			Product.builder().name("SPRING").price(30000).stock(100).build();
		Product product2 = 
			Product.builder().name("JPA").price(40000).stock(200).build();
		Product product3 = 
			Product.builder().name("MYBATIS").price(20000).stock(300).build();
		/*
		 * 연관설정
		 * Provider --> Product
		 * Product --> Provider
		 * OWNER TABLE(X)
		 */
		provider.getProducts().add(product1);
		provider.getProducts().add(product2);
		provider.getProducts().add(product3);
		product1.setProvider(provider);
		product2.setProvider(provider);
		product3.setProvider(provider);
		providerRepository.save(provider);
	}

	@DisplayName("2-2.공급자+제품들저장")
	@Test
	@Transactional
	@Rollback(false)
	void providerWithProductsSave2() {
		Provider provider=providerRepository.findById(5L).get();
		Product product1 = 
			Product.builder().name("SPRING").price(30000).stock(100).build();
		Product product2 = 
			Product.builder().name("JPA").price(40000).stock(200).build();
		Product product3 = 
			Product.builder().name("MYBATIS").price(20000).stock(300).build();
		/*
		 * 연관설정
		 * Provider --> Product
		 * Product --> Provider
		 * OWNER TABLE(X)
		 */
		provider.getProducts().add(product1);
		provider.getProducts().add(product2);
		provider.getProducts().add(product3);
		product1.setProvider(provider);
		product2.setProvider(provider);
		product3.setProvider(provider);
		providerRepository.save(provider);
	}

	@DisplayName("3.공급자+제품들읽기")
	@Test
	@Transactional
	@Rollback(false)
	void providerWithProductsRead() {

	}

	@DisplayName("4.공급자+제품들삭제")
	@Test
	@Transactional
	@Rollback(false)
	void providerWithProductsDelete() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이삭제[CascadeType.REMOVE]------");

	}

	@DisplayName("5.공급자삭제 제품FK null")
	@Test
	@Transactional
	@Rollback(false)
	void providerDelete() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이안삭제[CascadeType.REMOVE]------");

	}
}
