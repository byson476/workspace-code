package com.itwill.ajax.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;

import com.itwill.ajax.domain.Guest;
import com.itwill.ajax.domain.News;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class SpringRestReponseController {

    /********** response string *********/
    @GetMapping(value="/response_string", produces = "text/plain;charset=UTF-8")
    public String response_string() {
        return "Hello string for javascript ajax request[한글]";
    }

    /********** response html *********/
    @GetMapping(value="/response_html", produces = "text/html;charset=UTF-8")
    public String response_html() {
        return "<h3>Hello string for javascript ajax request[한글]</h3><hr>";
    }

    /********** response bean *********/
    @GetMapping(value = "/response_json1",produces = "application/json;charset=UTF-8")
    public News response_json1() {
        return new News(1, "타이틀1", "중양일보", new Date().toLocaleString());
    }
    @GetMapping(value = "/response_json2",produces = "application/json;charset=UTF-8")
    public Guest response_json2() {
        return new Guest(1, "KIM", "2025/05/23", "guard1@gmail.com", "홈페이지", "타이틀", "내용");
    }
    @GetMapping("/response_json_list")
    public List<Guest> response_json_list() {
        Guest guest1 = new Guest(1, "KIM", "2025/05/23", "guard1@gmail.com", "홈페이지1", "타이틀1", "내용1");
        Guest guest2 = new Guest(2, "LEE", "2025/05/05", "guard2@gmail.com", "홈페이지1", "타이틀1", "내용1");
        Guest guest3 = new Guest(3, "PARK", "2025/05/30", "guard3@gmail.com", "홈페이지1", "타이틀1", "내용1");
        List<Guest> guestList = Arrays.asList(guest1, guest2, guest3);
        return guestList;
    }
    @GetMapping("/response_json_map")
    public Map<String, Object> response_json_map() {
        Guest guest = new Guest(1, "KIM", "2025/05/23", "guard1@gmail.com", "홈페이지1", "타이틀1", "내용1");
        
        Guest guest1 = new Guest(1, "KIM", "2025/05/23", "guard1@gmail.com", "홈페이지1", "타이틀1", "내용1");
        Guest guest2 = new Guest(2, "LEE", "2025/05/05", "guard2@gmail.com", "홈페이지1", "타이틀1", "내용1");
        Guest guest3 = new Guest(3, "PARK", "2025/05/30", "guard3@gmail.com", "홈페이지1", "타이틀1", "내용1");
        List<Guest> guestList = Arrays.asList(guest1, guest2, guest3);
        Map<String, Object> resultMap = new HashMap<String, Object>();
        resultMap.put("status", 1);
        resultMap.put("msg", "상세보기성공");
        resultMap.put("data1", guest);
        resultMap.put("data2", guestList);


        return resultMap;
    }

}
