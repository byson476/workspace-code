package com.itwill.guest.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.itwill.guest.GuestService;
import com.itwill.guest.dto.GuestDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

/*
1. GET  	/guests       		: 방명록리스트  (모든데이타요청)
2. GET  	/guests/{guest_no}  : 방명록상세보기(guest_no 데이타를요청)
3. POST 	/guests  	  		: 방명록쓰기	(데이타추가)
4. PUT  	/guests/{guest_no} 	: 방명록수정    (guest_no 데이타를수정)
5. DELETE 	/guests/{guest_no}	: 방명록삭제	(guest_no 데이타를삭제)
 */

@CrossOrigin(origins = "*")
@RestController
public class GuestRestController {

	@Autowired
	private GuestService guestService;

	
	@Operation(summary = "방명록리스트", description = "방명록전체를 조회합니다")
	@GetMapping(value = "/guests")
	public ResponseEntity<Map<String, Object>> guest_list() throws Exception {
		Map<String, Object> resultMap = new HashMap<>();
		int status = 1;
		String msg = "성공";
		List<GuestDto> data = new ArrayList<GuestDto>();
		data = guestService.guestList();
		resultMap.put("status", status);
		resultMap.put("msg", msg);
		resultMap.put("data", data);

		return ResponseEntity
				.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8")
				.body(resultMap);
	}
	@Operation(summary = "방명록상세보기")
	@Parameter(name="guest_no",description = "방명록의번호")
	@GetMapping(value = "/guests/{guest_no}")
	public ResponseEntity<Map<String, Object>> guest_deatil(@PathVariable(value = "guest_no") int guest_no)
			throws Exception {
		Map<String, Object> resultMap = new HashMap<>();
		int status = 1;
		String msg = "성공";
		List<GuestDto> data = new ArrayList<GuestDto>();
		/***************************************** */
		GuestDto guestDto = guestService.guestDetail(guest_no);
		if (guestDto != null) {
			data.add(guestDto);
		} else {
			status = 2;
			msg = "게시물이 존재하지않습니다.";
		}
		/**************************************** */

		resultMap.put("status", status);
		resultMap.put("msg", msg);
		resultMap.put("data", data);
		return ResponseEntity
				.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8")
				.body(resultMap);
	}
/*--------------------------------------------------------------------------*/
	@Operation(summary = "방명록쓰기")
	@PostMapping(value="/guests")
	public ResponseEntity<Map<String, Object>> guest_write_action(@RequestBody GuestDto guestDto) {
		Map<String, Object> resultMap = new HashMap<>();
		int status = 1;
		String msg = "성공";
		List<GuestDto> data = new ArrayList<GuestDto>();
		/******************************************/
		try {
			int insertGeustNo = guestService.guestWrite(guestDto);
			GuestDto newGuest=guestService.guestDetail(insertGeustNo);
			status=1;
			msg="성공";
			data.add(newGuest);
		} catch (Exception e) {
			e.printStackTrace();
			status=2;
			msg="방명록쓰기실패";
		}
		/******************************************/
		resultMap.put("status", status);
		resultMap.put("msg", msg);
		resultMap.put("data", data);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.header(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8")
				.body(resultMap);
	}

	@Operation(summary = "방명록수정", description = "전송되는아이디에해당하는게시물수정")
	@PutMapping(value = "/guests/{guest_no}")
	public ResponseEntity<Map<String, Object>> guest_modify_action(	@PathVariable("guest_no") int guest_no,
																	@RequestBody GuestDto guestDto) 
	{
		Map<String, Object> resultMap = new HashMap<>();
		int status = 1;
		String msg = "성공";
		List<GuestDto> data = new ArrayList<GuestDto>();
		/******************************************/
		try {
			guestDto.setGuestNo(guest_no);
			guestService.guestUpdate(guestDto);
			status=1;
			msg="수정성공";
			data.add(guestDto);
		} catch (Exception e) {
			e.printStackTrace();
			status=2;
			msg="수정실패";
		}
		/******************************************/
		resultMap.put("status", status);
		resultMap.put("msg", msg);
		resultMap.put("data", data);
		return ResponseEntity
				.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8")
				.body(resultMap);
	}

	@Operation(summary = "방명록삭제")
	@DeleteMapping(value = "/guests/{guest_no}")
	public ResponseEntity<Map<String, Object>> guest_remove_action(@PathVariable("guest_no") int guest_no) throws Exception{
		Map<String, Object> resultMap = new HashMap<>();
		int status = 1;
		String msg = "성공";
		List<GuestDto> data = new ArrayList<GuestDto>();
		/******************************************/
		guestService.guestDelete(guest_no);
		status=1;
		msg="";
		/******************************************/
		resultMap.put("status", status);
		resultMap.put("msg", msg);
		resultMap.put("data", data);
		return ResponseEntity
				.status(HttpStatus.OK)
				.header(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8")
				.body(resultMap);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> exceptionHandler(Exception e) {
		Map<String, Object> resultMap = new HashMap<>();
		/******************************************/
		int status = 3;
		String msg = "알수없는예외";
		List<GuestDto> data = new ArrayList<GuestDto>();
		/******************************************/
		resultMap.put("status", status);
		resultMap.put("msg", msg);
		resultMap.put("data", data);

		return ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.header(HttpHeaders.CONTENT_TYPE, "application/json;charset=UTF-8")
				.body(resultMap);
	}
/*--------------------------------------------------------------------------*/
}
