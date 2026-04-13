package com.example.review_project.controllers;

import com.example.review_project.entities.Hodnoceni;
import com.example.review_project.entities.Uzivatel;
import com.example.review_project.services.HodnoceniService;
import com.example.review_project.services.UzivatelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/hodnoceni")
public class HodnoceniController {

    @Autowired
    private HodnoceniService hodnoceniService;

    @Autowired
    private UzivatelService uzivatelService;

    @PostMapping("/pridat")
    @ResponseBody
    public Map<String, Object> pridejHodnoceniAjax(
            @RequestParam Integer podnik_id,
            @RequestParam Integer rating,
            @RequestParam String komentar,
            @RequestParam(required = false) Integer hodnoceni_id,
            Authentication authentication
    ) {
        Map<String,Object> result = new HashMap<>();

        if(authentication == null || !authentication.isAuthenticated()) {
            result.put("error","Musíte se přihlásit");
            return result;
        }

        String email = authentication.getName();
        Uzivatel user = uzivatelService.najdiPodleEmailu(email).orElse(null);
        if(user == null){
            result.put("error","Musíte se přihlásit");
            return result;
        }

        Hodnoceni h;
        if(hodnoceni_id != null && hodnoceni_id > 0){
            h = hodnoceniService.getById(hodnoceni_id);
            h.setHodnota(rating);
            h.setKomentar(komentar);
        } else {
            h = new Hodnoceni();
            h.setPodnikId(podnik_id);
            h.setHodnota(rating);
            h.setKomentar(komentar);
            h.setUzivatelId(user.getId());
        }
        hodnoceniService.save(h);

        double prumer = hodnoceniService.getByPodnikId(podnik_id)
                .stream().mapToInt(Hodnoceni::getHodnota).average().orElse(0);

        result.put("error", null);
        result.put("prumer", prumer);
        return result;
    }

    @PostMapping("/smazat")
    @ResponseBody
    public Map<String,Object> smazHodnoceniAjax(
            @RequestParam Integer hodnoceni_id,
            @RequestParam Integer podnik_id,
            Authentication authentication
    ){
        Map<String,Object> result = new HashMap<>();

        if(authentication == null || !authentication.isAuthenticated()) {
            result.put("error","Musíte se přihlásit");
            return result;
        }

        Hodnoceni h = hodnoceniService.getById(hodnoceni_id);
        if(h!=null) hodnoceniService.delete(h);

        double prumer = hodnoceniService.getByPodnikId(podnik_id)
                .stream().mapToInt(Hodnoceni::getHodnota).average().orElse(0);

        result.put("error", null);
        result.put("prumer", prumer);
        return result;
    }
}