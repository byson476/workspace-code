package com.itwill.guest.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.itwill.guest.GuestService;
import com.itwill.guest.dto.GuestDto;
import com.itwill.guest.entity.Guest;

import lombok.extern.log4j.Log4j2;
@Log4j2
@Controller
public class GuestController {
/*
/guest_main				forward:/template/guest_main.html
/guest_list				forward:/template/guest_list.html
/guest_view				forward:/template/guest_view.html
/guest_write_form		forward:/template/guest_write_form.html
/guest_write_action		redirect:guest_view
/guest_modify_form		forward:/template/guest_modify_form.html
/guest_modify_action		redirect:guest_view
/guest_remove_action	    redirect:guest_main
 */
	@Autowired
	private GuestService guestService;
	@GetMapping(value = {"/guest_main","/"})
	public String guest_main() {
		return "guest_main";
	}
	@GetMapping("/guest_list")
	public String guest_list(Model model) throws Exception{
		List<GuestDto> guestList=guestService.guestList();
		model.addAttribute("guestList", guestList);
		return "guest_list";
	}
	/*
	 * parameter에 guest_no가존재하지않으면
	 */
	@GetMapping(value="/guest_view",params = "!guest_no")
	public String guest_view()
			throws Exception {
		return "redirect:guest_main";
	}
	/*
	 * parameter에 guest_no가존재하면
	 */
	@GetMapping(value="/guest_view",params = "guest_no")
	public String guest_view(@RequestParam(value = "guest_no",required = true) int guest_no,Model model)
			throws Exception {
		GuestDto guestDto= guestService.guestDetail(guest_no);
		model.addAttribute("guest", guestDto);
		return "guest_view";
	}
	
	@GetMapping("/guest_write_form")
	public String guest_write_form() {
		return "guest_write_form";
	}
	
	
	/*
	@PostMapping("/guest_write_action")
	public String guest_write_action(@ModelAttribute Guest guest) 
			throws Exception{
		log.warn(guest);
		int guest_no=guestService.guestWrite(guest);
		return "redirect:guest_view?guest_no="+guest_no;
	}
	*/
	
	@PostMapping("/guest_write_action")
	public String guest_write_action(@RequestParam("guest_name") String guestName,
									@RequestParam("guest_email") String guestEmail,
									@RequestParam("guest_homepage") String guestHomepage,
									@RequestParam("guest_title") String guestTitle,
									@RequestParam("guest_content") String guestContent,
									RedirectAttributes redirectAttributes
									) 
			throws Exception{
		GuestDto guestDto=new GuestDto(null, guestName, null, guestEmail, guestHomepage, guestTitle, guestContent);
		int guest_no=guestService.guestWrite(guestDto);
		redirectAttributes.addAttribute("guest_no", guest_no);
		
		return "redirect:guest_view";
	}
	
	@PostMapping("/guest_remove_action")
	public String guest_remove_action(@RequestParam("guest_no") int guest_no) throws Exception {
		guestService.guestDelete(guest_no);
		return "redirect:guest_list";
	}
	
	
	@PostMapping("/guest_modify_form")
	public String guest_modify_form(@RequestParam("guest_no") int guest_no,Model model)throws Exception {
		GuestDto guestDto=guestService.guestDetail(guest_no);
		model.addAttribute("guest", guestDto);
		return "guest_modify_form";
	}
	
	/*
	@PostMapping("/guest_modify_action")
	public String guest_modify_action(@ModelAttribute Guest guest) throws Exception{
		guestService.guestUpdate(guest);
		return "redirect:guest_view?guest_no="+guest.getGuestNo();
	}
	*/
	@PostMapping("/guest_modify_action")
	public String guest_modify_action(@RequestParam("guest_no") int guest_no,
										@RequestParam("guest_name") String guest_name,
										@RequestParam("guest_email") String guest_email,
										@RequestParam("guest_homepage") String guest_homepage,
										@RequestParam("guest_title") String guest_title,
										@RequestParam("guest_content") String guest_content
										,RedirectAttributes redirectAttributes) throws Exception{
		
		GuestDto guestDto=GuestDto.builder()
				.guestNo(guest_no)
				.guestContent(guest_content)
				.guestEmail(guest_email)
				.guestHomepage(guest_homepage)
				.guestName(guest_name)
				.guestTitle(guest_title)
				.build();
		guestService.guestUpdate(guestDto);
		redirectAttributes.addAttribute("guest_no", guest_no);
		return "redirect:guest_view";
	}
	@GetMapping(value = {"/guest_write_action",
						"/guest_remove_action",
						"/guest_modify_action",
						"/guest_modify_form"}
	)
	public String guest_get() {
		return "redirect:guest_main";
	}

	
	
}










