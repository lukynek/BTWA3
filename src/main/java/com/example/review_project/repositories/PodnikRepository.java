package com.example.review_project.repositories;

import com.example.review_project.entities.Podnik;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PodnikRepository extends JpaRepository<Podnik, Integer> {
}