package com.itwill.jpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.itwill.jpa.entity.Guest;

public interface GuestRepository extends JpaRepository<Guest,Long> {

    public List<Guest> findByGuestName(String guestName);
    public List<Guest> findByGuestNameAndGuestEmail(String guestName,String guestEmail);
    public List<Guest> findByGuestNameOrGuestEmail(String guestName,String guestEmail);
    public List<Guest> findByGuestNoBetween(Long guestNo1,Long guestNo2);
    public List<Guest> findByGuestNoGreaterThan(Long guestNo);
    public List<Guest> findByGuestNoLessThanEqual(Long guestNo);

    public int removeByGuestEmail(String guestEmail);
    public int countByGuestEmail(String guestEmail);
    public boolean existsByGuestEmail(String guestEmail);

    
}
