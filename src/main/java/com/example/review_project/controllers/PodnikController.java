package com.example.review_project.controllers;

import com.example.review_project.entities.Hodnoceni;
import com.example.review_project.entities.Podnik;
import com.example.review_project.entities.Uzivatel;
import com.example.review_project.services.PodnikService;
import com.example.review_project.services.HodnoceniService;
import com.example.review_project.services.UzivatelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class PodnikController {

    @Autowired
    private PodnikService podnikService;

    @Autowired
    private HodnoceniService hodnoceniService;

    @Autowired
    private UzivatelService uzivatelService;

    @GetMapping("/podnik")
    public String podnik(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort,
            Model model
    ) {

        List<Podnik> podniky = podnikService.getAllWithRating();

        // SEARCH
        if (search != null && !search.isEmpty()) {
            podniky = podniky.stream()
                    .filter(p -> p.getNazev().toLowerCase().contains(search.toLowerCase()))
                    .toList();
        }

        // SORT
        if ("rating_desc".equals(sort)) {
            podniky = podniky.stream()
                    .sorted((a, b) -> Double.compare(b.getPrumerneHodnoceni(), a.getPrumerneHodnoceni()))
                    .toList();
        } else if ("rating_asc".equals(sort)) {
            podniky = podniky.stream()
                    .sorted((a, b) -> Double.compare(a.getPrumerneHodnoceni(), b.getPrumerneHodnoceni()))
                    .toList();
        } else if ("name_asc".equals(sort)) {
            podniky = podniky.stream()
                    .sorted((a, b) -> a.getNazev().compareToIgnoreCase(b.getNazev()))
                    .toList();
        } else if ("name_desc".equals(sort)) {
            podniky = podniky.stream()
                    .sorted((a, b) -> b.getNazev().compareToIgnoreCase(a.getNazev()))
                    .toList();
        }

        model.addAttribute("podniky", podniky);
        return "podniky";
    }

    @GetMapping("/podnik/{id}")
    public String detail(@PathVariable Integer id, @AuthenticationPrincipal UserDetails userDetails, Model model) {

        Podnik podnik = podnikService.getById(id);
        var hodnoceni = hodnoceniService.getByPodnikId(id);

        model.addAttribute("podnik", podnik);
        model.addAttribute("hodnoceni", hodnoceni);

        double prumer = hodnoceni.stream()
                .mapToInt(Hodnoceni::getHodnota)
                .average()
                .orElse(0);
        model.addAttribute("prumer", prumer);

        model.addAttribute("unikatniHodnoty",
                hodnoceni.stream()
                        .map(Hodnoceni::getHodnota)
                        .distinct()
                        .sorted()
                        .toList()
        );

        // moje hodnocení
        Hodnoceni mojeHodnoceni = null;
        if (userDetails != null) {
            Uzivatel uzivatel = uzivatelService.najdiPodleEmailu(userDetails.getUsername()).orElse(null);
            if (uzivatel != null) {
                mojeHodnoceni = hodnoceniService.getByPodnikIdAndUzivatelId(id, uzivatel.getId());
            }
        }
        model.addAttribute("mojeHodnoceni", mojeHodnoceni);

        return "podnik-detail";
    }
    @GetMapping("/podnik/{id}/hodnoceni")
    @ResponseBody
    public Map<String, Object> ajaxHodnoceni(@PathVariable Integer id) {
        var hodnoceni = hodnoceniService.getByPodnikId(id);
        double prumer = hodnoceni.stream().mapToInt(Hodnoceni::getHodnota).average().orElse(0);
        return Map.of("prumer", prumer);
    }
}