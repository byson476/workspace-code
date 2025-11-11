package com.itwill.jpa.relation.repository;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.itwill.SpringJpaApplicationTests;
import com.itwill.jpa.relation.entity.Address;
import com.itwill.jpa.relation.entity.Course;
import com.itwill.jpa.relation.entity.Tutor;

class TutorRepositoryTest extends SpringJpaApplicationTests{
	@Autowired
	AddressRepository addressRepository;
	
	@Autowired
	TutorRepository tutorRepository;
	
	
	@Test
	@Transactional
	@Rollback(false)
	void tutorWithCourseAndAddressSave() {
		
		
		Tutor tutor1=Tutor.builder()
					.name("김강사1")
					.email("kim1@gmail.com")
					.phone("111-1111")
					.dob(LocalDateTime.now().minusWeeks(1))
					.build();
		Tutor tutor2=Tutor.builder()
				.name("김강사2")
				.email("kim2@gmail.com")
				.phone("222-2222")
				.dob(LocalDateTime.now())
				.build();
		
		Address address=Address.builder()
				.street("서울호텔")
				.city("서울")
				.state("서울시")
				.zip("77777")
				.country("대한민국")
				.build();


		Course course1=Course.builder()
						.name("BEST PROGRAMMING")
						.description("베스트프로그래밍 강의입니다.")
						.startDate(LocalDateTime.now())
						.endDate(LocalDateTime.now().plusMonths(2))
						.build();		
		Course course2=Course.builder()
						.name("BEST JAVA")
						.description("베스트자바 강의입니다.")
						.startDate(LocalDateTime.now())
						.endDate(LocalDateTime.now().plusMonths(1))
						.build();		
		Course course3=Course.builder()
						.name("BEST SPRING")
						.description("베스트스프링 강의입니다.")
						.startDate(LocalDateTime.now())
						.endDate(LocalDateTime.now().plusMonths(3))
						.build();		
		/*****OWNER 테이블 *************/
		tutor1.setAddress(address);
		tutor2.setAddress(address);
		/*****OWNER 테이블 아님*********/
		tutor1.getCourses().add(course1);
		tutor1.getCourses().add(course2);
		course1.setTutor(tutor1);
		course2.setTutor(tutor1);

		tutor2.getCourses().add(course3);
		course3.setTutor(tutor2);

		tutorRepository.save(tutor1);
		tutorRepository.save(tutor2);

		

	}
	@Test
	@Transactional
	@Rollback(true)
	void selectTutorWithCousesAndAddress() {
		Tutor tutor1=tutorRepository.findById(1L).get();
		System.out.println(">>> "+tutor1);
		System.out.println(">>> "+tutor1.getAddress());
		System.out.println(">>> "+tutor1.getCourses());
	

	}
}
