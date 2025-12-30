package org.example.mini_projet_springboot_hymeleaf.controllers;

import org.example.mini_projet_springboot_hymeleaf.entities.Cours;
import org.example.mini_projet_springboot_hymeleaf.entities.Filiere;
import org.example.mini_projet_springboot_hymeleaf.services.CoursService;
import org.example.mini_projet_springboot_hymeleaf.services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cours")
public class CoursController {
    private final CoursService coursService;
    private final FiliereService filiereService;

    public CoursController(CoursService coursService, FiliereService filiereService) {
        this.coursService = coursService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listeCours(Model model) {
        List<Cours> cours = coursService.getAllCours();
        model.addAttribute("coursList", cours);
        return "cours/liste";
    }

    @GetMapping("/nouveau")
    public String afficherFormulaireAjout(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.findAllFilieres());
        return "cours/formulaire";
    }

    @PostMapping("/ajouter")
    public String ajouterCours(@ModelAttribute Cours cours, @RequestParam(value = "filiereId", required = false) Long filiereId) {
        if (filiereId != null) {
            Filiere filiere = filiereService.findFiliereById(filiereId);
            cours.setFiliere(filiere);
        }
        coursService.ajouterCours(cours);
        return "redirect:/cours";
    }

    @GetMapping("/modifier/{id}")
    public String afficherFormulaireEdit(@PathVariable Long id, Model model) {
        Cours cours = coursService.getCoursById(id);
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.findAllFilieres());
        return "cours/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifierCours(@PathVariable Long id, @ModelAttribute("cours") Cours coursForm, @RequestParam(value = "filiereId", required = false) Long filiereId) {
        Cours coursExistant = coursService.getCoursById(id);
        coursExistant.setIntitule(coursForm.getIntitule());
        coursExistant.setCode(coursForm.getCode());
        if (filiereId != null) {
            Filiere nouvelleFiliere = filiereService.findFiliereById(filiereId);
            coursExistant.setFiliere(nouvelleFiliere);
        }
        coursService.updateCours(coursExistant);
        return "redirect:/cours";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimerCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return "redirect:/cours";
    }
}
