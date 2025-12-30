package org.example.mini_projet_springboot_hymeleaf.controllers;

import org.example.mini_projet_springboot_hymeleaf.entities.Cours;
import org.example.mini_projet_springboot_hymeleaf.entities.Eleve;
import org.example.mini_projet_springboot_hymeleaf.entities.Filiere;
import org.example.mini_projet_springboot_hymeleaf.services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listeFilieres(Model model) {
        List<Filiere> filieres = filiereService.findAllFilieres();
        model.addAttribute("filieres", filieres);
        return "filieres/liste";
    }

    @GetMapping("/nouveau")
    public String afficherFormulaireAjout(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/formulaire";
    }

    @PostMapping("/ajouter")
    public String ajouterFiliere(@ModelAttribute Filiere filiere) {
        filiereService.ajouterFiliere(filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/modifier/{id}")
    public String afficherFormulaireEdit(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.findFiliereById(id);
        model.addAttribute("filiere", filiere);
        return "filieres/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifierFiliere(@PathVariable Long id, @ModelAttribute("filiere") Filiere filiereForm) {
        Filiere filiereExistante = filiereService.findFiliereById(id);
        filiereExistante.setCode(filiereForm.getCode());
        filiereExistante.setNom(filiereForm.getNom());
        filiereService.updateFiliere(filiereExistante);
        return "redirect:/filieres";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimerFiliere(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }

    @GetMapping("/{id}")
    public String detailsFiliere(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.findFiliereById(id);
        List<Eleve> eleves = filiereService.findAllEleves(id);
        List<Cours> cours = filiereService.findAllCours(id);
        model.addAttribute("filiere", filiere);
        model.addAttribute("eleves", eleves);
        model.addAttribute("cours", cours);
        return "filieres/details";
    }
}
