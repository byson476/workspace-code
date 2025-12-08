package com.itwill.security.user.dto;

import com.itwill.security.user.entity.UserAuthority;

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
public class UserAuthorityDto {

    private Long no;          // user_authority.no
    private String authority; // ROLE_USER, ROLE_ADMIN 등

       // Entity → DTO
    public static UserAuthorityDto toDto(UserAuthority entity) {
        if (entity == null) return null;

        return UserAuthorityDto.builder()
                .no(entity.getNo())
                .authority(entity.getAuthority())
                .build();
    }
}
