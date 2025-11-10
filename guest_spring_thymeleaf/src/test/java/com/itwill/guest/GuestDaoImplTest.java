package com.itwill.guest;

import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import lombok.extern.log4j.Log4j2;
@SpringBootTest
@Log4j2
class GuestDaoImplTest {
	@Autowired
	GuestDao guestDao;
	@Test
	void testInsert() {
		fail("Not yet implemented");
	}

	@Test
	void testUpdate() {
		fail("Not yet implemented");
	}

	@Test
	void testDelete() {
		fail("Not yet implemented");
	}

	@Test
	void testFindByGuestNo() {
		fail("Not yet implemented");
	}

	@Test
	void testFindByAll() throws Exception{
		List<Guest> guestList=guestDao.findByAll();
		log.info(guestList);
		Assertions.assertNotNull(guestList);
		Assertions.assertTrue(guestList.size()>0);
		Assertions.assertNotNull(guestList.get(0));
		
	}

}
