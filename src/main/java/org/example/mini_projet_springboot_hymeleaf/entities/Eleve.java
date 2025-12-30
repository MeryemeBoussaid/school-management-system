package org.example.mini_projet_springboot_hymeleaf.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "eleves")
public class Eleve {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_eleve")
    private Long id;
    @Column(name = "nom")
    private String nom;
    @Column(name = "prenom")
    private String prenom;

    //jointures
    @OneToOne(mappedBy = "eleve", cascade = CascadeType.ALL, orphanRemoval = true)
    private DossierAdministratif dossieradminitratif;

    @ManyToOne
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

    @ManyToMany
    @JoinTable(name = "eleve_cours" ,
               joinColumns = @JoinColumn(name = "eleve_id"),
               inverseJoinColumns = @JoinColumn(name = "cours_id")
    )
    private List<Cours> cours;

    //getters et setters
    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public DossierAdministratif getDossieradminitratif() {
        return dossieradminitratif;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public List<Cours> getCours() {
        return cours;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setDossieradminitratif(DossierAdministratif dossieradminitratif) {
        this.dossieradminitratif = dossieradminitratif;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public void setCours(List<Cours> cours) {
        this.cours = cours;
    }

    public Eleve() {
    }
}
