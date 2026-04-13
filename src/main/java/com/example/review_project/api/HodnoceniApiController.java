package com.example.review_project.api;

import com.example.review_project.entities.Hodnoceni;
import com.example.review_project.services.HodnoceniService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hodnoceni")
public class HodnoceniApiController {

    @Autowired
    private HodnoceniService hodnoceniService;

    // GET ALL
    @GetMapping
    public List<Hodnoceni> getAll() {
        return hodnoceniService.getVsechny();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Hodnoceni getById(@PathVariable Integer id) {
        return hodnoceniService.getById(id);
    }

    // CREATE
    @PostMapping
    public Hodnoceni create(@RequestBody Hodnoceni h) {
        return hodnoceniService.save(h);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Hodnoceni update(@PathVariable Integer id, @RequestBody Hodnoceni h) {
        Hodnoceni existujici = hodnoceniService.getById(id);

        existujici.setHodnota(h.getHodnota());
        existujici.setKomentar(h.getKomentar());
        existujici.setPodnikId(h.getPodnikId());
        existujici.setUzivatelId(h.getUzivatelId());

        return hodnoceniService.save(existujici);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        Hodnoceni h = hodnoceniService.getById(id);
        hodnoceniService.delete(h);
    }
}