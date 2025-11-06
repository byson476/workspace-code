package com.itwill.jpa.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.itwill.jpa.entity.Guest;

@SpringBootTest
public class GuestRepositoryTest {
    @Autowired
    private GuestRepository guestRepository;
    
    @DisplayName("방명록 저장")
    @Test
    void save(){
        Guest saveGuest=Guest.builder().build();

        guestRepository.save(saveGuest);
    }

}
