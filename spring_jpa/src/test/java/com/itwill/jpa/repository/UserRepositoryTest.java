package com.itwill.jpa.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
@SpringBootTest
@ActiveProfiles("user")
public class UserRepositoryTest {
    
    @Autowired 
    UserRepository userRepository;
    
    @Test
    void testFindByName() {
        System.out.println(">>>"+userRepository.findByName("김경호1"));
    }
    @Test
    void testGetByName() {
          System.out.println(">>>"+userRepository.getByName("김경호1"));
    }

    @Test
    void testReadByName() {
          System.out.println(">>>"+userRepository.readByName("김경호1"));
    }

    @Test
    void testSearchByName() {
          System.out.println(">>>"+userRepository.searchByName("김경호1"));
    }


    @Test
    void testFindByNameAndEmail() {
        System.out.println(">>>"+userRepository.findByNameAndEmail("김경호1","guard1@gmail.com"));
    }

      @Test
    void testFindByNameOrEmail() {
         System.out.println(">>>"+userRepository.findByNameOrEmail("김경호1","guard2@gmail.com"));
    }

    @Test
    void testFindByNameContains() {

    }

    @Test
    void testFindByNameEndingWith() {

    }

    @Test
    void testFindByNameLike() {

    }

  

    @Test
    void testFindByNameOrderByUserIdDesc() {

    }

    @Test
    void testFindByNameStartingWith() {

    }

    @Test
    void testFindFirst1ByNameOrderByUserIdDesc() {

    }

    @Test
    void testFindTop10ByNameOrderByUserIdDesc() {

    }

    @Test
    void testFindTop1ByNameOrderByUserIdDesc() {

    }

    @Test
    void testFindTop2ByNameOrderByUserIdDesc() {

    }

    @Test
    void testFindTop3ByNameOrderByUserIdDesc() {

    }

    
}
