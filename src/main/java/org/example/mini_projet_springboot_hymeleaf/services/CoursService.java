package org.example.mini_projet_springboot_hymeleaf.services;

import org.example.mini_projet_springboot_hymeleaf.entities.Cours;
import org.example.mini_projet_springboot_hymeleaf.entities.Filiere;
import org.example.mini_projet_springboot_hymeleaf.repositories.CoursRepository;
import org.example.mini_projet_springboot_hymeleaf.repositories.FiliereRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CoursService {
    private final CoursRepository coursRepository;
    private final FiliereRepository filiereRepository;

    public CoursService(CoursRepository coursRepository, FiliereRepository filiereRepository) {
        this.coursRepository = coursRepository;
        this.filiereRepository = filiereRepository;
    }

    public Cours ajouterCours(Cours cours) {
        return coursRepository.save(cours);
    }
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }
    public Cours getCoursById(Long id) {
        return coursRepository.findById(id).orElse(null);
    }
    public Cours updateCours(Cours cours) {
        return coursRepository.save(cours);
    }
    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }
    public Cours affecterFiliere(Long idFiliere,Long idCours ) {
        Cours cours = coursRepository.findById(idCours).orElse(null);
        Filiere filiere = filiereRepository.findById(idFiliere).orElse(null);
        if (cours != null && filiere != null) {
            cours.setFiliere(filiere);
            return coursRepository.save(cours);
        }
        throw new RuntimeException("cours ou filiere n'existe pas");
    }
}
