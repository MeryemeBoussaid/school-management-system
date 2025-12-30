package org.example.mini_projet_springboot_hymeleaf.services;

import org.example.mini_projet_springboot_hymeleaf.entities.Cours;
import org.example.mini_projet_springboot_hymeleaf.entities.DossierAdministratif;
import org.example.mini_projet_springboot_hymeleaf.entities.Eleve;
import org.example.mini_projet_springboot_hymeleaf.entities.Filiere;
import org.example.mini_projet_springboot_hymeleaf.repositories.CoursRepository;
import org.example.mini_projet_springboot_hymeleaf.repositories.EleveRepository;
import org.example.mini_projet_springboot_hymeleaf.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class EleveService {
    //injection par constructeur
    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;

    public EleveService(EleveRepository eleveRepository, FiliereRepository filiereRepository, CoursRepository coursRepository) {
        this.eleveRepository = eleveRepository;
        this.filiereRepository = filiereRepository;
        this.coursRepository = coursRepository;
    }

    @Transactional
    public Eleve ajouterEleve(Eleve eleve) {
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setEleve(eleve);
        eleve.setDossieradminitratif(dossier);
        Eleve  savedeleve = eleveRepository.save(eleve);
        Long id = savedeleve.getId();
        dossier.setDateCreation(LocalDate.now());
//        String nomFiliere = (savedeleve.getFiliere() != null) ? savedeleve.getFiliere().getCode() : "DEFAULT";
//        String matricule = nomFiliere + "-" + dossier.getDateCreation() + "-" + id;
//        savedeleve.getDossieradminitratif().setNumeroInscription(matricule);
        mettreAJourMatricule(savedeleve);
        eleveRepository.save(savedeleve);
        return savedeleve;

    }

    public List<Eleve> getAllEleves() {
        return eleveRepository.findAll();
    }

    public Eleve getEleveById(Long id) {
        return eleveRepository.findById(id).orElse(null);
    }

    public Eleve updateEleve(Eleve eleve) {
        return eleveRepository.save(eleve);
    }
    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }
    public Eleve affecterFiliere(Long idFiliere , Long idEleve){
        Eleve eleve = eleveRepository.findById(idEleve).orElse(null);
        Filiere filiere = filiereRepository.findById(idFiliere).orElse(null);
        if (eleve != null && filiere != null) {
            eleve.setFiliere(filiere);
            mettreAJourMatricule(eleve);
            eleveRepository.save(eleve);
        }
        return eleve;
    }

    public void inscrireCours(Long idEleve, Long idCours) {
        Eleve eleve = eleveRepository.findById(idEleve).orElse(null);
        Cours cours = coursRepository.findById(idCours).orElse(null);

        if (eleve != null && cours != null) {
            if (!eleve.getCours().contains(cours)) {
                eleve.getCours().add(cours);
                eleveRepository.save(eleve);
            }
        }
    }
    private void mettreAJourMatricule(Eleve eleve) {
        String codeFiliere = (eleve.getFiliere() != null) ? eleve.getFiliere().getCode() : "AUCUNE";
        Long id = eleve.getId();
        int annee = eleve.getDossieradminitratif().getDateCreation().getYear();
        String matricule = codeFiliere + "-" + annee + "-" + id;
        eleve.getDossieradminitratif().setNumeroInscription(matricule);
    }

}
