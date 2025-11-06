package com.itwill.jpa.repository;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.itwill.jpa.entity.User;

@SpringBootTest
public class UserRepositoryTest {
    @Autowired
    UserRepository userRepository;

    @DisplayName("사용자정의select")
    @Test
    void customselect() {
        System.out.println("-------------------------------------------");
        System.out.println(">>>findByName:" + userRepository.findByName("김경호1"));
        System.out.println(">>>searchByName:" + userRepository.searchByName("김경호1"));
        System.out.println(">>>readByName:" + userRepository.readByName("김경호1"));
        System.out.println(">>>getByName:" + userRepository.getByName("김경호1"));
        System.out.println("------------------limit  & order------------");
        System.out.println(userRepository.findByNameOrderByUserIdDesc("김경호1"));
        System.out.println(userRepository.findFirst1ByNameOrderByUserIdDesc("김경호1"));
        System.out.println(userRepository.findFirst2ByNameOrderByUserIdDesc("김경호1"));
        System.out.println(userRepository.findFirst3ByNameOrderByUserIdDesc("김경호1"));
        System.out.println(userRepository.findTop10ByNameOrderByUserIdDesc("김경호1"));
        System.out.println("------------------like----------------------");
        System.out.println(userRepository.findByNameContains("김경호1"));
        System.out.println(userRepository.findByNameStartingWith("김경호2"));
        System.out.println(userRepository.findByNameEndingWith("김경호3"));
        System.out.println(userRepository.findByNameLike("%1%"));
        System.out.println(userRepository.findByNameLike("김경호__"));

        System.out.println("------------------native SQL----------------------");
        System.out.println(userRepository.findByNameOrEmailSQL("김경호1", "guard1@gmail.com"));
        System.out.println("------------------JPQL----------------------");
        System.out.println(userRepository.findByNameOrEmailJPQL1("김경호1", "guard1@gmail.com"));
        System.out.println(userRepository.findByNameOrEmailJPQL2("김경호1", "guard1@gmail.com"));
    }

    @DisplayName("회원저장")
    @Test
    void save() {
        for (int i = 1; i <= 100; i++) {
            int id = (int) (Math.random() * 10) + 1;
            User user = User.builder()
                    .userId("user" + i)
                    .password("1111")
                    .name("김경호" + id)
                    .email("guard" + i + "@gmail.com")
                    .build();
            User savedUser = userRepository.save(user);
            System.out.println(savedUser);
        }
    }

    @DisplayName("회원PK로찾기")
    @Test
    void findById() {
        Optional<User> optionalUser = userRepository.findById("user1");
        if (optionalUser.isPresent()) {
            System.out.println(optionalUser.get());
        }
    }

    @DisplayName("회원수정")
    @Test
    void update() {
        User findUser1 = userRepository.findById("user1").get();
        findUser1.setName("제임스1");
        userRepository.save(findUser1);
    }

    @DisplayName("회원삭제")
    @Test
    void delete() {
        userRepository.deleteById("user1");
    }
}