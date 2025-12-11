package com.itwill.security.user.entity;

import org.springframework.security.core.GrantedAuthority;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.itwill.security.user.dto.UserAuthorityDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user_authority")
public class UserAuthority /*implements GrantedAuthority*/ {
	@SequenceGenerator(name = "user_authority_no_seq", sequenceName = "user_authority_no_seq", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_authority_no_seq")

	@Id
	private Long no;

	@Column(nullable = false)
	private String authority;

	//@JsonIgnoreProperties
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "userid", referencedColumnName = "userid")
	private User user;

	//@Override
	public String getAuthority() {
		return authority;
	}

	
	 // DTO → Entity
    public static UserAuthority toEntity(UserAuthorityDto dto) {
        if (dto == null) return null;

        return UserAuthority.builder()
                .no(dto.getNo())
                .authority(dto.getAuthority())
                .build();
    }
	
   
}
