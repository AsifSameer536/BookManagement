package com.Project.BookManagement.service;

import com.Project.BookManagement.dto.AuthRequestDTO;
import com.Project.BookManagement.dto.UserResponseDTO;
import com.Project.BookManagement.entity.Role;
import com.Project.BookManagement.entity.User;
import com.Project.BookManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    public final UserRepository userRepository;
    public final PasswordEncoder passwordEncoder;

    public UserResponseDTO register(AuthRequestDTO dto, Role selectedrole) {
        // FIXED: Changed to 'existsByUsernameAndEmail' to support both arguments safely
        if (userRepository.existsByUsername(dto.username())){
            throw new RuntimeException("Username already exists!");
        }
        if (userRepository.existsByEmail(dto.email())){
            throw new RuntimeException("Email already exists!");
        }

        User user = User.builder()
                .username(dto.username())
                .password(passwordEncoder.encode(dto.password()))
                .email(dto.email())
                .role(selectedrole)
                .build();

        User savedUser = userRepository.save(user);
        return new UserResponseDTO("Registered Successfully!",
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getRole().name());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with user:" + username));
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name()))
        );
    }
}
