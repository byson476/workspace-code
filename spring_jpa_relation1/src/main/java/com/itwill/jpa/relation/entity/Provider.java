package com.itwill.jpa.relation.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Provider {
	@Id
	@SequenceGenerator(name = "provider_seq",allocationSize = 1)
	@GeneratedValue( strategy = GenerationType.SEQUENCE,generator = "provider_seq")
	private Long id;
	private String name;
	
	@OneToMany(mappedBy = "provider")
	private List<Product> products=new ArrayList<Product>();

}
