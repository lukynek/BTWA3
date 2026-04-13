package com.example.review_project.services;

import com.example.review_project.entities.Uzivatel;
import com.example.review_project.repositories.UzivatelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UzivatelService {

    @Autowired
    private UzivatelRepository uzivatelRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Uzivatel registrace(String email, String heslo) {
        if (uzivatelRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Uživatel s tímto emailem už existuje");
        }

        String zahashovaneHeslo = passwordEncoder.encode(heslo);

        Uzivatel uzivatel = new Uzivatel();
        uzivatel.setEmail(email);
        uzivatel.setHeslo(zahashovaneHeslo);

        return uzivatelRepository.save(uzivatel);
    }

    public Optional<Uzivatel> najdiPodleEmailu(String email) {
        return uzivatelRepository.findByEmail(email);
    }
}