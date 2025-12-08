package com.itwill.security.user.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.itwill.security.user.entity.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private String userId;
    private String password;
    private String name;
    private String email;
    // 권한 정보
    @Builder.Default
    private List<UserAuthorityDto> authorities = new ArrayList<>();


     public static UserDto toDto(User userEntity) {
        if (userEntity == null) return null;

        return UserDto.builder()
                .userId(userEntity.getUserId())
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                // password는 응답에 포함하지 않는 것이 안전!
                .authorities(
                    userEntity.getAuthorities().stream()
                        .map(UserAuthorityDto::toDto)
                        .collect(Collectors.toList())
                )
                .build();
    }
}
