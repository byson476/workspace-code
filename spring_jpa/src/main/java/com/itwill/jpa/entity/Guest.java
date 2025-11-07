package com.itwill.jpa.entity;

import java.sql.Date;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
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
@Table(name="guest")
@SequenceGenerator(name="GUEST_SEQ",initialValue = 1,allocationSize = 1)
@DynamicUpdate
public class Guest {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "GUEST_SEQ")
	private Long guestNo;
	@Column(name="guestName",length = 100)
	private String guestName;

	@CreationTimestamp//JPA insert시 자동삽입
	@ColumnDefault(value = "sysdate")
	private Date guestDate;
	private String guestEmail;
	private String guestHomepage;
	private String guestTitle;
	private String guestContent;

}
