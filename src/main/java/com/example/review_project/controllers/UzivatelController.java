package com.example.review_project.controllers;

import com.example.review_project.entities.Uzivatel;
import com.example.review_project.services.UzivatelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UzivatelController {

    @Autowired
    private UzivatelService uzivatelService;

    @GetMapping("/")
    public String index(Model model, @RequestParam(required = false) String loginError) {
        model.addAttribute("showLogin", true);
        if (loginError != null) {
            model.addAttribute("loginError", "Chybné přihlašovací údaje!");
        }
        return "index";
    }

    // Registrace
    @PostMapping("/registrace")
    public String registraceSubmit(@RequestParam String email,
                                   @RequestParam String heslo,
                                   @RequestParam String hesloPotvrzeni,
                                   Model model) {
        if (!heslo.equals(hesloPotvrzeni)) {
            model.addAttribute("registraceError", "Hesla se neshodují!");
            model.addAttribute("showRegister", true);
            return "index";
        }
        try {
            Uzivatel uzivatel = uzivatelService.registrace(email, heslo);
            model.addAttribute("registraceSuccess", "Registrace proběhla úspěšně! Přihlašte se.");
            model.addAttribute("showLogin", true);
            return "index";
        } catch (Exception e) {
            model.addAttribute("registraceError", "Email už je registrovaný!");
            model.addAttribute("showRegister", true);
            return "index";
        }
    }
}