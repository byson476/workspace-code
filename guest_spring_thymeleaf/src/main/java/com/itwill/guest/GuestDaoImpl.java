package com.itwill.guest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.itwill.guest.mapper.GuestMapper;
@Repository
public class GuestDaoImpl implements GuestDao{
	@Autowired
	private GuestMapper guestMapper;
	public GuestDaoImpl() {
	}
	@Override
	public int insert(Guest guest) throws Exception {
		int insertRowCount=guestMapper.insert(guest);
		return guest.getGuestNo();
	}

	@Override
	public int update(Guest guest) throws Exception {
		int rowCount= guestMapper.update(guest);
		return rowCount;
	}

	@Override
	public int delete(int guestNo) throws Exception {
		int rowCount= guestMapper.delete(guestNo);
		return rowCount;
	}
	@Override
	public Guest findByGuestNo(int guestNo) throws Exception {
		Guest guest= guestMapper.findByGuestNo(guestNo);
		return guest;
	}

	@Override
	public List<Guest> findByAll() throws Exception {
		List<Guest> guestList= guestMapper.findByAll();
		return guestList;
	}

}











