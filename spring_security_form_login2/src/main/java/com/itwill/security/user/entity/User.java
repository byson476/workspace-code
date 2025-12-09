package com.itwill.security.user.entity;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.itwill.security.user.dto.UserAuthorityDto;
import com.itwill.security.user.dto.UserDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {

    @Id
    @Column(name = "userid")
    private String userId;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;
    //@JsonIgnoreProperties
    @Builder.Default
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private Set<UserAuthority> authorities = new HashSet<>();

    /*
     * @Builder.Default
     * private boolean enabled = true;
     * 
     * @Builder.Default
     * private boolean accountNonExpired = true;
     * 
     * @Builder.Default
     * private boolean accountNonLocked = true;
     * 
     * @Builder.Default
     * private boolean credentialsNonExpired = true;
     */
    public void addAuthority(UserAuthority authority) {
        authorities.add(authority);
        authority.setUser(this);
    }

    public static User toEntity(UserDto userDto) {
        if (userDto == null)
            return null;

        // 1. 기본 필드 세팅 (authorities는 builder에서 건들지 않음)
        User userEntity = User.builder()
                .userId(userDto.getUserId())
                .password(userDto.getPassword())
                .name(userDto.getName())
                .email(userDto.getEmail())
                .build(); // -> @Builder.Default 로 authorities = new HashSet<>() 초기화됨

        // 2. 권한 DTO -> 엔티티 변환해서 추가
        if (userDto.getAuthorities() != null) {
            userDto.getAuthorities().stream()
                    .map(userAuthorityDto -> UserAuthority.builder()
                            .no(userAuthorityDto.getNo())
                            .authority(userAuthorityDto.getAuthority())
                            .build())
                    .forEach(userEntity::addAuthority);
        }

        return userEntity;
    }

}
