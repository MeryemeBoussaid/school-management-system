package org.example.mini_projet_springboot_hymeleaf.services;

import org.example.mini_projet_springboot_hymeleaf.entities.Cours;
import org.example.mini_projet_springboot_hymeleaf.entities.Eleve;
import org.example.mini_projet_springboot_hymeleaf.entities.Filiere;
import org.example.mini_projet_springboot_hymeleaf.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FiliereService {
    //injection par constructeur
    private final FiliereRepository filiereRepository;
    public FiliereService(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    public Filiere ajouterFiliere(Filiere filiere) {
        //verifier de ne pas ajouter une filiere avec un code deja existant
        List<Filiere> filiereList = filiereRepository.findAll();
        for (Filiere f: filiereList) {
            if (f.getCode().equals(filiere.getCode())) {
                throw new RuntimeException("une filiere avec le meme code existe deja");
            }
        }
        return filiereRepository.save(filiere);
    }
    public List<Filiere> findAllFilieres() {
        return filiereRepository.findAll();
    }
    public Filiere findFiliereById(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }
    public Filiere updateFiliere(Filiere filiere) {
        return filiereRepository.save(filiere);
    }
    public void deleteFiliere(Long id) {
        Optional<Filiere> filiere = filiereRepository.findById(id);
        if (filiere.isPresent()) {
            Filiere f = filiere.get();
            if (!f.getEleves().isEmpty()) {
                throw new RuntimeException("Impossible de supprimer la filière : des élèves y sont inscrits");
            }
            if (!f.getCours().isEmpty()) {
                throw new RuntimeException("Impossible de supprimer la filière : des cours y sont rattachés");
            }
            filiereRepository.deleteById(id);
        } else {
            throw new RuntimeException("Filière non trouvée avec l'ID : " + id);
        }
    }
    public List<Eleve> findAllEleves(Long id) {
        Filiere filiere = findFiliereById(id);
        if (filiere == null) {
            throw new RuntimeException("Filière non trouvée avec l'ID : " + id);
        }
        return filiere.getEleves();
    }
    public List<Cours> findAllCours(Long id) {
        Filiere filiere = findFiliereById(id);
        if (filiere == null) {
            throw new RuntimeException("Filière non trouvée avec l'ID : " + id);
        }
        return filiere.getCours();
    }
}
