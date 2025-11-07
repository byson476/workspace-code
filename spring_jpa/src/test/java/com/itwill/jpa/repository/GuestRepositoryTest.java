package com.itwill.jpa.repository;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import com.itwill.jpa.entity.Guest;

import jakarta.transaction.Transactional;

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
        System.out.println("--------findAll----------");
        List<Guest> guestList= guestRepository.findAll();
        System.out.println("### "+guestList.size()+"-->"+guestList.get(guestList.size()-1));
        System.out.println("--------count----------");
        System.out.println("### "+guestRepository.count());
        System.out.println("--------existsById----------");
        System.out.println("### "+guestRepository.existsById(100L));
        System.out.println("### "+guestRepository.existsById(7L));


    }
    @Test
    void delete(){
        guestRepository.deleteById(16L);
    }

    @Test
    //@Transactional
    //@Rollback(false)
    void update(){
        Guest guest1=guestRepository.findById(1L).get();
        System.out.println("guest 1:"+guest1);
        guest1.setGuestName("김창섭");
        guest1.setGuestEmail("change@naver.com");
        guestRepository.save(guest1);
    }


    @DisplayName("사용자정의메쏘드")
    @Test
    @Transactional
    @Rollback(false)
    void customMethod() throws Exception{
        System.out.println(">>> "+guestRepository.findByGuestName("guest1"));
        System.out.println(">>> "+guestRepository.findByGuestNameAndGuestEmail("guest1","guest1@gmail.com"));
        System.out.println(">>> "+guestRepository.findByGuestNameOrGuestEmail("guest1","guest2@gmail.com"));
        System.out.println(">>> "+guestRepository.findByGuestNoBetween(1L,10L));
        System.out.println(">>> "+guestRepository.findByGuestNoGreaterThan(10L).size());
        System.out.println(">>> "+guestRepository.findByGuestNoLessThanEqual(10L).size());
        System.out.println(">>> "+guestRepository.findByGuestNoLessThanEqual(10L).size());
        System.out.println("--------removeByGuestEmail-------");
        System.out.println(">>> "+guestRepository.removeByGuestEmail("guest1@gmail.com"));
        System.out.println(">>> "+guestRepository.countByGuestEmail("guest1@gmail.com"));
        System.out.println(">>> "+guestRepository.existsByGuestEmail("guest1@gmail.com"));
    
    }


}
