package com.itwill.jpa.relation.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;

import com.itwill.SpringJpaApplicationTests;
import com.itwill.jpa.relation.entity.Address;
import com.itwill.jpa.relation.entity.Student;

import jakarta.transaction.Transactional;

class StudentRepositoryTest extends SpringJpaApplicationTests {
	@Autowired
	StudentRepository studentRepository;
	@Autowired
	AddressRepository addressRepository;
	
	
	
	@Test
	void saveStudentWithAddress() {
		/********************* CascadeType.PERSIST**************** */
		Address address=Address.builder()
				.street("강릉호텔")
				.city("강릉")
				.state("강원")
				.zip("343434")
				.country("대한민국")
				.build();
		
		Student student=Student.builder()
						.name("학생1")
						.email("student1@gmai.com")
						.dob(new Date())
						.phone("111-22222")
						.build();

		student.setAddress(address);

		studentRepository.save(student);
	
	}
	@Test
	@Transactional
	@Rollback(false)
	void selectStudentWithAddress() {
		/************** FetchType.LAZY ****************/
		System.out.println("------------select * from student----------------");
		Student student1=studentRepository.findById(1L).get();
		System.out.println(">>>"+student1);
		System.out.println("-------------select * from address----------------");
		Address address1=student1.getAddress();
		System.out.println(">>>"+address1);

	}



}
