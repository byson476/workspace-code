package com.itwill.guest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itwill.guest.dto.GuestDto;
import com.itwill.guest.entity.Guest;
import com.itwill.guest.repository.GuestRepository;

/*
 * - 방명록(guest) 관리 비즈니스로직(업무)를 수행하는 클래스
 * - GUI객체(스윙,서블릿,JSP)에서 직접접근(메쏘드호출)하는클래스
 * - GuestDao객체를 이용해서 데이타베이스에 접근하는클래스
 */
@Service
public class GuestServiceImpl implements GuestService {
	@Autowired
	private GuestRepository guestRepository;

	/*
	 * 방명록쓰기
	 */
	@Override
	public int guestWrite(GuestDto guestDto)
			throws Exception {
		Guest guest = Guest.toEntity(guestDto);
		Guest guestEntity = guestRepository.save(guest);
		return guestEntity.getGuestNo();
	}

	/*
	 * 방명록번호로 1개보기
	 */
	@Override
	public GuestDto guestDetail(int guest_no) throws Exception {
		Optional<Guest> optionalGuest= guestRepository.findById(guest_no);
		if(optionalGuest.isPresent()){
			return GuestDto.toDto(optionalGuest.get());
		}else{
			return null;
		}
		
	}

	/*
	 * 방명록번호로삭제
	 */
	@Override
	public int guestDelete(int guest_no)
			throws Exception {
				 guestRepository.deleteById(guest_no);
		return 0;
	}

	/*
	 * 방명록 리스트보기
	 */
	@Override
	public List<GuestDto> guestList() throws Exception {
		List<GuestDto> guestDtoList = new ArrayList<GuestDto>();
		List<Guest> guestEntityList = guestRepository.findAll();
		for (Guest guestEntity : guestEntityList) {
			guestDtoList.add(GuestDto.toDto(guestEntity));
		}
		return guestDtoList;
	}

	/*
	 * 방명록수정
	 */
	@Override
	public int guestUpdate(GuestDto guestDto) throws Exception {
		return guestRepository.save(Guest.toEntity(guestDto)).getGuestNo();
	}

	/*
	 * 방명록 전체,이름,제목,내용 으로검색해서 리스트보기
	 */

	public List<GuestDto> findByGuest(int searchType, String searchString) throws Exception {
		List<GuestDto> guestList = new ArrayList<GuestDto>();
		switch (searchType) {
			case GuestService.GUEST_SEARCH_BY_ALL:
				guestList = null;
				break;
			case GuestService.GUEST_SEARCH_BY_NAME:
				guestList = null;
				break;
			case GuestService.GUEST_SEARCH_BY_TITLE:
				guestList = null;
				break;
			case GuestService.GUEST_SEARCH_BY_CONTENT:
				guestList = null;
				break;
		}
		return guestList;
	}

}