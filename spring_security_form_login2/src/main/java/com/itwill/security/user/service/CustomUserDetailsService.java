package com.itwill.security.user.service;

import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.itwill.security.user.dto.UserDetailsImpl;
import com.itwill.security.user.entity.User;
import com.itwill.security.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true) // ★ 세션 열어둔 상태에서 엔티티 접근
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println(">>>> loadUserByUsername:"+username);
        
         User userEntity = userRepository.findByUserId(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username)); 
        /*
        Optional<User> user =  userRepository.findByUserId(username);
       
        if(user.isEmpty()){
                throw new UsernameNotFoundException("User not found: " + username);
        }
         */       
        // 여기서 authorities 컬렉션을 완전히 초기화 + 변환
        Collection<? extends GrantedAuthority> authorities =
                userEntity.getAuthorities().stream()
                        .map(auth -> new SimpleGrantedAuthority(auth.getAuthority()))
                        .collect(Collectors.toSet());
                        

        return new UserDetailsImpl(
                userEntity.getUserId(),
                userEntity.getPassword(),
                authorities,
                true,
                true,
                true,
                true
        );
    }
}
