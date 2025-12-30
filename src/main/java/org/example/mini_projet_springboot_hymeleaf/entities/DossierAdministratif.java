package org.example.mini_projet_springboot_hymeleaf.entities;



import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "dossier_administratif")
public class DossierAdministratif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dossier")
    private Long Id;
    @Column(name = "num_inscription")
    private String numeroInscription;
    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "id_eleve")
    private Eleve eleve;

    //getters et setters
    public Long getId() {
        return Id;
    }

    public String getNumeroInscription() {
        return numeroInscription;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public Eleve getEleve() {
        return eleve;
    }

    public void setId(Long id) {
        Id = id;
    }

    public void setNumeroInscription(String  numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
    }

    public DossierAdministratif() {
    }
}
