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
    void testFindByNameAndEmail() {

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
    void testFindByNameOrEmail() {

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

    @Test
    void testGetByName() {

    }

    @Test
    void testReadByName() {

    }

    @Test
    void testSearchByName() {

    }
}
