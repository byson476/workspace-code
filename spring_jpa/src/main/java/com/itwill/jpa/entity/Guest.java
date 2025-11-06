package com.itwill.jpa.entity;

import java.sql.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity(name = "guest")
@Table(name = "guest")
@DynamicUpdate
public class Guest {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long guestNo;
	@Column(name = "guestName", length = 50)
	private String guestName;
	@CreationTimestamp // JPA insert시 자동삽입
	private Date guestDate;
	private String guestEmail;
	private String guestHomepage;
	private String guestTitle;
	private String guestContent;
	@Override
	public String toString() {
		return "Guest [guestNo=번호" + guestNo + ", guestName=" + guestName + ", guestDate=" + guestDate + ", guestEmail="
				+ guestEmail + ", guestHomepage=" + guestHomepage + ", guestTitle=" + guestTitle + ", guestContent="
				+ guestContent + "]";
	}
	
}
