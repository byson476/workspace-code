package com.itwill.jpa.relation.repository;



import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.itwill.jpa.relation.entity.Category;
import com.itwill.jpa.relation.entity.Product;

import jakarta.transaction.Transactional;


@SpringBootTest
public class CategoryRepositoryTest {
	@Autowired
	private CategoryRepository categoryRepository;


	@DisplayName("1.카테고리+제품들저장")
	@Test
	@Transactional
	@Rollback(false)
	void categoryWithProductsSave() {
		/*************** [CascadeType.PERSIST] **************/
		Category category=Category.builder().code("06").name("AI").build();
		Product product1=Product.builder().name("ChatGPT").price(33000).stock(100).build(); 
		Product product2=Product.builder().name("Gemini").price(56000).stock(200).build(); 
		/*
		 * 연관관계설정[OWNER 테이블이 아닌경우]
		 * Category-->Product
		 * Product-->Category
		 */
		category.getProducts().add(product1);
		product1.setCategory(category);
		
		category.getProducts().add(product2);
		product2.setCategory(category);

		categoryRepository.save(category);
	}

	@DisplayName("2.카테고리+제품들 읽기")
	@Test
	@Transactional
	@Rollback(false)
	void categoryWithProductsRead() {
		System.out.println("1.-----------------------------");
		Category category1= categoryRepository.findById(1L).get();
		System.out.println("2.-----------------------------");
		List<Product> products=category1.getProducts();
		for (Product product : products) {
			System.out.println(">>> "+product.getId()+","+product.getName());	
		}
	}

	@DisplayName("3.카테고리+제품들  삭제")
	@Test
	@Transactional
	@Rollback(false)
	void categoryWithProductsDelete() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이삭제[CascadeType.REMOVE]------");
		Category category1 = categoryRepository.findById(1L).get();
		categoryRepository.delete(category1);
		//categoryRepository.deleteById(1L);

	}

	@DisplayName("4.카테고리만삭제 제품은  FK null")
	@Test
	@Transactional
	@Rollback(false)
	void categoryDelete() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이안삭제[CascadeType.REMOVE(X)]------");
		Category category1=categoryRepository.findById(1L).get();
		Category category2=categoryRepository.findById(2L).get();
		List<Product> products=category1.getProducts();
		for(Product p:products){
			p.setCategory(null);
		}
		categoryRepository.delete(category1);
 
	}

}
