package org.example.mini_projet_springboot_hymeleaf.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("titre", "Gestion Scolaire");
        return "index"; // Retourne la vue index.html
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("titre", "Accueil - Gestion Scolaire");
        return "index";
    }
}
