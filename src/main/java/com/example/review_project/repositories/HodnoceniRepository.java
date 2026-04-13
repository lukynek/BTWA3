package com.example.review_project.repositories;

import com.example.review_project.entities.Hodnoceni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface HodnoceniRepository extends JpaRepository<Hodnoceni, Integer> {

    Optional<Hodnoceni> findByUzivatelIdAndPodnikId(Integer uzivatelId, Integer podnikId);

    @Query("SELECT AVG(h.hodnota) FROM Hodnoceni h WHERE h.podnikId = :podnikId")
    Double getAverageRating(Integer podnikId);
}