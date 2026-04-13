package com.example.review_project.services;

import com.example.review_project.entities.Uzivatel;
import com.example.review_project.repositories.UzivatelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UzivatelDetailsService implements UserDetailsService {

    @Autowired
    private UzivatelRepository uzivatelRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Uzivatel uzivatel = uzivatelRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Uživatel nenalezen"));

        return User.withUsername(uzivatel.getEmail())
                .password(uzivatel.getHeslo())
                .authorities("USER") // jednoduchá role
                .build();
    }
}