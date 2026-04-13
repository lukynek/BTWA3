package com.example.review_project.services;

import com.example.review_project.entities.Hodnoceni;
import com.example.review_project.repositories.HodnoceniRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HodnoceniService {

    @Autowired
    private HodnoceniRepository hodnoceniRepository;

    // Přidání hodnocení, pokud uživatel ještě nehodnotil podnik
    public Hodnoceni pridejHodnoceni(Hodnoceni hodnoceni) {
        Optional<Hodnoceni> existujici = hodnoceniRepository
                .findByUzivatelIdAndPodnikId(hodnoceni.getUzivatelId(), hodnoceni.getPodnikId());
        if (existujici.isPresent()) {
            throw new RuntimeException("Uživatel už hodnotil tento podnik!");
        }
        return hodnoceniRepository.save(hodnoceni);
    }

    public Hodnoceni getById(Integer id) {
        return hodnoceniRepository.findById(id).orElse(null);
    }

    public List<Hodnoceni> getVsechny() {
        return hodnoceniRepository.findAll();
    }

    public double getAverageRating(Integer podnikId) {
        Double avg = hodnoceniRepository.getAverageRating(podnikId);
        return avg != null ? Math.round(avg * 10.0) / 10.0 : 0.0;
    }

    public List<Hodnoceni> getByPodnikId(Integer podnikId) {
        return hodnoceniRepository.findAll()
                .stream()
                .filter(h -> h.getPodnikId().equals(podnikId))
                .toList();
    }

    public Hodnoceni getByPodnikIdAndUzivatelId(Integer podnikId, Integer uzivatelId) {
        return hodnoceniRepository.findByUzivatelIdAndPodnikId(uzivatelId, podnikId).orElse(null);
    }

    public Hodnoceni save(Hodnoceni hodnoceni) {
        return hodnoceniRepository.save(hodnoceni);
    }
    public void delete(Hodnoceni hodnoceni) {
        hodnoceniRepository.delete(hodnoceni);
    }
}