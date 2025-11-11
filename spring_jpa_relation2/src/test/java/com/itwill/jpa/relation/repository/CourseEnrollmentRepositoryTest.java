package com.itwill.jpa.relation.repository;

import java.util.Date;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.itwill.SpringJpaApplicationTests;
import com.itwill.jpa.relation.entity.Course;
import com.itwill.jpa.relation.entity.CourseEnrollment;
import com.itwill.jpa.relation.entity.Student;

class CourseEnrollmentRepositoryTest extends SpringJpaApplicationTests{
	@Autowired
	CourseEnrollmentRepository courseEnrollmentRepository;
	@Autowired
	StudentRepository studentRepository;
	@Autowired
	CourseRepository courseRepository;
	
	@Test
	@Transactional
	@Rollback(false)
	void saveCourseEnrollmentWithStudentAndCourse1() {
		/********************* CascadeType.PERSIST***************** */
		CourseEnrollment courseEnrollment1=CourseEnrollment.builder().build();
		Student student1=Student.builder()
				.name("학생1")
				.email("student1@gmai.com")
				.dob(new Date())
				.phone("111-22222")
			   .build();
		Course course1=Course.builder()
				.name("재미있는 스프링부트")
				.name("개콘보다잼있음").build();

		courseEnrollment1.setStudent(student1);
		courseEnrollment1.setCourse(course1);
				
		courseEnrollmentRepository.save(courseEnrollment1);
		
	}
	
	@Transactional
	@Rollback(false)
	@Test
	void saveCourseEnrollmentWithStudentAndCourse2() {
		/********************* CascadeType.PERSIST***************** */
		CourseEnrollment courseEnrollment1=CourseEnrollment.builder().build();
		Student student1=studentRepository.findById(1L).get();
		Course course3=courseRepository.findById(3L).get();
		courseEnrollment1.setStudent(student1);
		courseEnrollment1.setCourse(course3);
		courseEnrollmentRepository.save(courseEnrollment1);
	}
	@Test
	@Transactional
	@Rollback(false)
	void selectCourseEnrollmentWithStudentAndCourse() {
		System.out.println("1.---------------------------");
		CourseEnrollment courseEnrollment1=courseEnrollmentRepository.findById(1L).get();
		System.out.println(">>> "+ courseEnrollment1);
		System.out.println("2.---------------------------");
		Student student1=courseEnrollment1.getStudent();
		System.out.println(">>> " +student1);
		Course course1=courseEnrollment1.getCourse();
		System.out.println(">>> " +course1);
	}
	
}
