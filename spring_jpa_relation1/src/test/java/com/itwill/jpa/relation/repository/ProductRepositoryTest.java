package com.itwill.jpa.relation.repository;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.itwill.jpa.relation.entity.Category;
import com.itwill.jpa.relation.entity.Product;
import com.itwill.jpa.relation.entity.ProductDetail;

import jakarta.transaction.Transactional;

@SpringBootTest
public class ProductRepositoryTest {
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private CategoryRepository categoryRepository;

	@DisplayName("1.제품+제품상세 저장")
	@Test
	@Transactional
	@Rollback(false)
	void productWithProductDetailSave() {
		System.out.println("--------------productWithProductDetailSave-------------------");
		/*
		 * 연관관계설정(OWNER테이블아닌경우)
		 * Product에 ProductDetail set
		 * ProductDetail에 Product set
		 */
		Product product = Product.builder().name("JPA").price(20000).build();

		ProductDetail productDetail = ProductDetail.builder().description("JAP상세").build();
		product.setProductDetail(productDetail);
		productDetail.setProduct(product);

		productRepository.save(product);
	}

	@DisplayName("2.제품+제품상세 읽기")
	@Test
	@Transactional
	@Rollback(false)
	void productWithProductDetailRead() {
		/*
		 * 연관관계설정(OWNER테이블아닌경우)
		 * Product-->ProductDetail
		 */
		System.out.println("--------------productWithProductDetailRead-------------------");
		Product product = productRepository.findById(1L).get();
		System.out.println(">>> "+product.getId()+","+product.getName());
		ProductDetail productDetail = product.getProductDetail();
		System.out.println(">>> "+productDetail.getId()+","+productDetail.getDescription());
	}

	
	@DisplayName("3-1.제품+카테고리 저장1")
	@Test
	@Transactional
	@Rollback(false)
	void productWithCategorySave1() {
		/********************* CascadeType.PERSIST **********************/
		Category category1 = Category.builder()
				.code("A01")
				.name("프로그래밍")
				.build();
		Category category2 = Category.builder()
				.code("A02")
				.name("취미")
				.build();
		Product product1 = 
			Product.builder().name("SPRING").price(30000).stock(100).build();
		Product product2 = 
			Product.builder().name("JPA").price(40000).stock(200).build();
		Product product3 = 
			Product.builder().name("CLIMBING").price(20000).stock(300).build();
		
		/*
		 * 연관관계설정
		 * Product-->Category[OWNER테이블인경우]
		 */
		product1.setCategory(category1);
		product2.setCategory(category1);
		product3.setCategory(category2);

		productRepository.save(product1);
		productRepository.save(product2);
		productRepository.save(product3);

	}

	/*******************************************************/
	
	@DisplayName("3-2.제품+카테고리 저장2")
	@Test
	@Transactional
	@Rollback(false)
	void productWithCategorySave2() {
		/********************* CascadeType.MERGE **********************/
		Product product1=Product.builder().name("JAVA1").price(30000).stock(100).build();
		Product product2=Product.builder().name("SPRING").price(40000).stock(200).build();
		Product product3=Product.builder().name("HTML").price(27000).stock(120).build();
		Category category4 =categoryRepository.findById(4L).get();
		
		//Category category4 =Category.builder().id(4L).build();
		product1.setCategory(category4); 
		product2.setCategory(category4); 
		product3.setCategory(category4); 

		productRepository.save(product1);
		productRepository.save(product2);
		productRepository.save(product3);
	}

	/*******************************************************/

	/**************** product :category ********************/
	@Test
	@DisplayName("5.제품+카테고리읽기")
	@Transactional
	@Rollback(false)
	void productWithCategoryRead() {
		System.out.println("-------------5.제품+카테고리읽기[FetchType=LAZY]----------------");
		Product product1=productRepository.findById(1L).get();
		System.out.println(">>>> Product ==> "+product1.getId()+","+product1.getName());
		Category category=product1.getCategory();
		System.out.println(">>>> Category ==>"+category.getId()+","+category.getName());
	}
	
	@DisplayName("6.제품+제품상세  삭제")
	@Test
	@Transactional
	@Rollback(false)
	void productWithProductDetail() {
		System.out.println("----부모엔티티삭제시자식엔티티도같이삭제[CascadeType.REMOVE]------");
		Product product1 = productRepository.findById(1L).get();
		productRepository.delete(product1);
		//productRepository.deleteById(1L);
	

	}
}