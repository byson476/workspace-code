package com.itwill.jpa.repository;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.itwill.jpa.entity.Guest;

@SpringBootTest
@ActiveProfiles("guest")
public class GuestRepositoryTest {
    @Autowired
    private GuestRepository guestRepository;
    
    @DisplayName("방명록 저장")
    @Test
    void save(){
        for(int i=1;i<=100;i++){
        Guest saveGuest=Guest.builder()
                        .guestName("김경호"+i)
                        .guestEmail("kim"+i+"@guard.co.kr")
                        .guestHomepage("http://www.naver.com")
                        .guestTitle("제목"+i)
                        .guestContent("내용"+i)
                        .build();
       Guest savedGuest = guestRepository.save(saveGuest);
       System.out.println(savedGuest);
       }
    }
    @DisplayName("방명록찾기")
    @Test
    void select(){
        
        System.out.println("--------findById----------");
        Optional<Guest> guestOptional =  guestRepository.findById(1L);
        if(guestOptional.isPresent()){
            Guest guest=guestOptional.get();
            System.out.println("### "+guest);
        }else{
            System.out.println("guest 없다.");
        }
    }

}
