package org.example.mini_projet_springboot_hymeleaf.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "filieres")
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "filiere_id")
    private Long idFiliere;
    @Column(name = "code")
    private String code;
    @Column(name = "nom")
    private String nom;

    //jointures
    @OneToMany(mappedBy = "filiere" , cascade = CascadeType.ALL)
    private List<Eleve> eleves;

    @OneToMany(mappedBy = "filiere", cascade = CascadeType.ALL)
    private List<Cours> cours = new ArrayList<>();

    //getters et setters
    public Filiere() {

    }

    //getter et setters
    public Long getIdFiliere() {
        return idFiliere;
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public List<Eleve> getEleves() {
        return eleves;
    }

    public void setIdFiliere(Long idFiliere) {
        this.idFiliere = idFiliere;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEleves(List<Eleve> eleves) {
        this.eleves = eleves;
    }

    public List<Cours> getCours() {
        return cours;
    }

    public void setCours(List<Cours> cours) {
        this.cours = cours;
    }
}
