package org.example.mini_projet_springboot_hymeleaf.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cours")
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cours_id")
    private Long id;
    @Column(name = "code")
    private String code;
    @Column(name = "intitule")
    private String intitule;

    //jointures
    @ManyToMany(mappedBy = "cours")
    private List<Eleve> eleves = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

    //getters et setters
    public Long getId() {
        return id;
    }

    public String getIntitule() {
        return intitule;
    }

    public String getCode() {
        return code;
    }

    public List<Eleve> getEleves() {
        return eleves;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public void setEleves(List<Eleve> eleves) {
        this.eleves = eleves;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public Cours() {
    }
}
