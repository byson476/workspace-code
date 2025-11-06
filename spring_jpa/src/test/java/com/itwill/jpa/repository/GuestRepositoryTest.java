package com.itwill.jpa.repository;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.itwill.jpa.entity.Guest;

import jakarta.transaction.Transactional;

@SpringBootTest
public class GuestRepositoryTest {
    @Autowired
    private GuestRepository guestRepository;

    @DisplayName("방명록저장")
    @Test
    void save() {
        for (int i = 1; i <= 100; i++) {
            Guest saveGuest1 = Guest.builder()
                    .guestName("김경호" + i)
                    .guestEmail("kim" + i + "@naver.com")
                    .guestHomepage("http://www.naver.com")
                    .guestTitle("제목" + i)
                    .guestContent("내용" + i)
                    .build();
            Guest guest1 = guestRepository.save(saveGuest1);
            System.out.println(guest1);
        }
    }

    @DisplayName("방명록찾기")
    @Test
    void select() {
        System.out.println("---------findById---------");
        Optional<Guest> guestOptional = guestRepository.findById(52L);
        if (guestOptional.isPresent()) {
            Guest guest = guestOptional.get();
            System.out.println(guest);
        }
        System.out.println(guestRepository.findById(53L).get());
        System.out.println("---------findAll---------");
        List<Guest> guestList = guestRepository.findAll();
        System.out.println(guestList.size() + "-->" + guestList.get(99));
        System.out.println("---------count---------");
        System.out.println(guestRepository.count());
        System.out.println("---------existsById---------");
        System.out.println(guestRepository.existsById(500L));
        System.out.println(guestRepository.existsById(52L));
    }

    @Test
    @DisplayName("방명록수정")
    void update() {
        Guest guest1 = guestRepository.findById(1L).get();
        System.out.println("guest 1L:" + guest1);
        guest1.setGuestName("김창섭9");
        guestRepository.save(guest1);
        /*
         * Guest updateGuest2 = Guest.builder()
         * .guestNo(2L)
         * .guestName("김경호수정2")
         * .guestEmail("kim2@change.com")
         * .guestHomepage("www.naver2.com")
         * .guestTitle("제목2")
         * .guestContent("내용2")
         * .build();
         */
        Guest updateGuest2 = guestRepository.findById(2L).get();
        updateGuest2.setGuestContent("변경콘텐트5");
        updateGuest2.setGuestHomepage("홈페이지5");
        updateGuest2.setGuestDate(new Date(System.currentTimeMillis()));
        guestRepository.save(updateGuest2);
    }

    @Test
    void delete() {
        guestRepository.deleteById(16L);
        Optional<Guest> guestOptional = guestRepository.findById(99L);
        if (guestOptional.isPresent()) {
            Guest guest99 = guestOptional.get();
            guestRepository.delete(guest99);
        }

    }

    @DisplayName("사용자정의메쏘드")
    @Test
    @Transactional
    @Rollback(false)
    void custom_method() throws Exception {
        System.out.println(">>>" + guestRepository.findByGuestName("김경호1"));
        System.out.println(">>>" + guestRepository.findByGuestNameAndGuestEmail("김경호1", "kim1@naver.com"));
        System.out.println(">>>" + guestRepository.findByGuestNameOrGuestEmail("김경호1", "kim2@naver.com"));
        System.out.println(">>>" + guestRepository.findByGuestNoBetween(1L, 10L));
        System.out.println(">>>" + guestRepository.removeByGuestEmail("kim2@naver.com"));
        System.out.println(">>>" + guestRepository.countByGuestEmail("kim3@naver.com"));
        System.out.println(">>>" + guestRepository.existsByGuestEmail("kim200@naver.com"));

    }

}
