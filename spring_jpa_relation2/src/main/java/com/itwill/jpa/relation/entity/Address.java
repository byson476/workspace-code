package com.itwill.jpa.relation.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/*
이름      널?       유형            
------- -------- ------------- 
NO      NOT NULL NUMBER(10)    
NAME    NOT NULL VARCHAR2(50)  
PHONE   NOT NULL VARCHAR2(100) 
ADDRESS          VARCHAR2(200) 
 */
@Entity
@Table(name = "address")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Address {

	@Id
	@SequenceGenerator(name = "ADDRESS_ADDR_ID_SEQ", sequenceName = "ADDRESS_ADDR_ID_SEQ", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ADDRESS_ADDR_ID_SEQ")
	private Long addrId;
	private String street;
	private String city;
	private String state;
	private String zip;
	private String country;
	@ToString.Exclude
	@Builder.Default
	@OneToMany(mappedBy = "address")
	private List<Student> students=new ArrayList<Student>();
	
	@ToString.Exclude
	@Builder.Default
	@OneToMany(mappedBy = "address")
	private List<Tutor> tutors=new ArrayList<Tutor>();
}
