package com.itwill.jpa.relation.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
이름       널?       유형           
-------- -------- ------------ 
TUTOR_ID NOT NULL NUMBER(11)   
NAME     NOT NULL VARCHAR2(50) 
EMAIL    NOT NULL VARCHAR2(50) 
PHONE             VARCHAR2(15) 
DOB               DATE         
ADDR_ID           NUMBER(11) 
*/
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Tutor {
	@Id
	@SequenceGenerator(name = "TUTOR_TUTOR_ID_SEQ", sequenceName = "TUTOR_TUTOR_ID_SEQ", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TUTOR_TUTOR_ID_SEQ")
	private Long tutorId;
	private String name;
	private String email;
	private String phone;
	private LocalDateTime dob;

}
