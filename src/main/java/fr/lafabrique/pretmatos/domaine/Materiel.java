package fr.lafabrique.pretmatos.domaine;

import jakarta.persistence.*;


@Entity
public class Materiel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id = null;
    private String nom;
    private String numeroInventaire;

    @Enumerated(EnumType.STRING)
    private Categorie categorie;

    private boolean actif = true;

    protected Materiel() {
        // Nothing
    }

    public Materiel(String nom, String numeroInventaire, Categorie categorie) {
        this.nom = nom;
        this.numeroInventaire = numeroInventaire;
        this.categorie = categorie;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getNumeroInventaire() {
        return numeroInventaire;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }
}
