package com.example.review_project.services;

import com.example.review_project.entities.Podnik;
import com.example.review_project.repositories.PodnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PodnikService {

    @Autowired
    private PodnikRepository podnikRepository;

    public List<Podnik> getAll() {
        return podnikRepository.findAll();
    }

    public Podnik getById(Integer id) {
        return podnikRepository.findById(id).orElse(null);
    }

    @Autowired
    private HodnoceniService hodnoceniService;

    public List<Podnik> getAllWithRating() {
        List<Podnik> podniky = podnikRepository.findAll();

        for (Podnik p : podniky) {
            double avg = hodnoceniService.getAverageRating(p.getId());
            p.setPrumerneHodnoceni(avg);
        }

        return podniky;
    }
}