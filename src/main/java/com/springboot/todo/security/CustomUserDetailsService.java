package com.springboot.todo.security;

import com.springboot.todo.entity.User;
import com.springboot.todo.exceptions.ResourceNotFoundException;
import com.springboot.todo.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRep;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRep.findByUserNameOrEmail(username,username)
                .orElseThrow(()->new ResourceNotFoundException("User Not FOUND"));
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .map((role) -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toSet());
        return new org.springframework.security.core.userdetails.User(username,null,authorities);
    }
}
