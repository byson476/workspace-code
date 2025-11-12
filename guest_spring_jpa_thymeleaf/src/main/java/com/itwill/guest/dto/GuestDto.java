package com.itwill.guest.dto;

import java.util.Date;

import com.itwill.guest.entity.Guest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GuestDto {
    private Integer guestNo;
	private String guestName;
	private Date guestDate;
	private String guestEmail;
	private String guestHomepage;
	private String guestTitle;
	private String guestContent;

    public static GuestDto toDto(Guest guestEntity){
        return GuestDto.builder()
                .guestNo(guestEntity.getGuestNo())
                .guestName(guestEntity.getGuestName())
                .guestDate(guestEntity.getGuestDate())
                .guestEmail(guestEntity.getGuestEmail())
                .guestHomepage(guestEntity.getGuestHomepage())
                .guestTitle(guestEntity.getGuestTitle())
                .guestContent(guestEntity.getGuestContent())
                .build();
    }

    @Override
    public String toString() {
        return "GuestDto [guestNo=" + guestNo + ", guestName=" + guestName + ", guestDate=" + guestDate
                + ", guestEmail=" + guestEmail + ", guestHomepage=" + guestHomepage + ", guestTitle=" + guestTitle
                + ", guestContent=" + guestContent + "]\n";
    }

	
	
}
