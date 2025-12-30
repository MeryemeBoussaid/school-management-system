package org.example.mini_projet_springboot_hymeleaf.controllers;

import org.example.mini_projet_springboot_hymeleaf.entities.Eleve;
import org.example.mini_projet_springboot_hymeleaf.services.CoursService;
import org.example.mini_projet_springboot_hymeleaf.services.EleveService;
import org.example.mini_projet_springboot_hymeleaf.services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/eleves")
public class EleveController {
    //injection par constructeur
    private final EleveService eleveService;
    private final FiliereService filiereService;
    private final CoursService coursService;

    public EleveController(EleveService eleveService, FiliereService filiereService, CoursService coursService) {
        this.eleveService = eleveService;
        this.filiereService=filiereService;
        this.coursService=coursService;
    }
    @GetMapping
    public String listeEleves(Model model){
        List<Eleve> eleves = eleveService.getAllEleves();
        model.addAttribute("eleves", eleves);
        return "eleves/liste";
    }

    @GetMapping("/nouveau")
    public String afficherFormulaireAjout(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.findAllFilieres());
        return "eleves/formulaire";
    }

    @PostMapping("/add")
    public String addEleve(@ModelAttribute("eleve") Eleve eleve, @RequestParam(value = "idFiliere", required = false) Long idFiliere) {
        Eleve eleveSauvegarde = eleveService.ajouterEleve(eleve);
        if (idFiliere != null) {
            eleveService.affecterFiliere(idFiliere, eleveSauvegarde.getId());
        }
        return "redirect:/eleves";
    }

    @GetMapping("/{id}")
    public String detailsEleve(@PathVariable Long id, Model model){
        Eleve eleve = eleveService.getEleveById(id);
        model.addAttribute("eleve", eleve);
        return "eleves/details";
    }

    @GetMapping("/modifier/{id}")
    public String afficherFormulaireEdit(@PathVariable Long id, Model model){
        Eleve eleve = eleveService.getEleveById(id);
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filiereService.findAllFilieres());
        return "eleves/formulaire";
    }

    @PostMapping("/modifier/{id}")
    public String modifierEleve(@PathVariable Long id, @ModelAttribute("eleve") Eleve eleveFormulaire, @RequestParam(value = "idFiliere", required = false) Long idFiliere) {
        Eleve eleveExistant = eleveService.getEleveById(id);
        eleveExistant.setNom(eleveFormulaire.getNom());
        eleveExistant.setPrenom(eleveFormulaire.getPrenom());
        if (idFiliere != null) {
            eleveService.affecterFiliere(idFiliere, id);
        }
        eleveService.updateEleve(eleveExistant);
        return "redirect:/eleves";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimerEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @PostMapping("/{id}/inscrire-cours")
    public String inscrireCours(@PathVariable Long id,
                                @RequestParam Long coursId) {
        eleveService.inscrireCours(id, coursId);
        return "redirect:/eleves/" + id;
    }

    @PostMapping("/{id}/affecter-filiere")
    public String affecterFiliere(@PathVariable Long id,
                                  @RequestParam Long filiereId) {
        eleveService.affecterFiliere(filiereId, id);
        return "redirect:/eleves/" + id;
    }

}
