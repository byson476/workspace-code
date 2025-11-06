package com.itwill.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itwill.jpa.entity.Guest;
import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    public List<Guest> findByGuestName(String guestName);
    /*
     * No property 'guestNickname' found for type 'Guest'
     * public List<Guest> findByGuestNickname(String guestNickname);
     */

    public List<Guest> findByGuestNameAndGuestEmail(String guestName, String guestEmail);

    public List<Guest> findByGuestNameOrGuestEmail(String guestName, String guestEmail);

    public List<Guest> findByGuestNoBetween(Long guestNo1, Long guestNo2);

    public List<Guest> findByGuestNoGreaterThan(Long guestNo);

    public List<Guest> findByGuestNoLessThanEqual(Long guestNo);

    int removeByGuestEmail(String guestEmail);

    int countByGuestEmail(String guestEmail);

    boolean existsByGuestEmail(String guestEmail);

}
