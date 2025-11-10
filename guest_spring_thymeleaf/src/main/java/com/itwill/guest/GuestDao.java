package com.itwill.guest;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

public interface GuestDao {

	int insert(Guest guest) throws Exception;

	int update(Guest guest) throws Exception;

	int delete(int guestNo) throws Exception;

	Guest findByGuestNo(int guestNo) throws Exception;
	
	List findByAll() throws Exception;
	

}