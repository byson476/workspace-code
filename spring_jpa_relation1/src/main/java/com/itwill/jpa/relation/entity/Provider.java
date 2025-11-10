package com.itwill.jpa.relation.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data

@Entity
public class Provider {
	@Id
	@SequenceGenerator(name = "provider_seq",allocationSize = 1)
	@GeneratedValue( strategy = GenerationType.SEQUENCE,generator = "provider_seq")
	private Long id;
	private String name;
	@CreationTimestamp//JPA에서 생성시간 자동입력
	@ColumnDefault("sysdate")
	private Date createdAt;
	@UpdateTimestamp//JPA에서 수정시간자동입력
	@ColumnDefault("sysdate")
	private Date updatedAt;


	@OneToMany(mappedBy = "provider",cascade = {CascadeType.PERSIST,CascadeType.MERGE})
	@Builder.Default
	private List<Product> products=new ArrayList<Product>();

}
