package fr.lafabrique.pretmatos.api.dto;

import fr.lafabrique.pretmatos.domaine.Categorie;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;


public record MaterielDTO(Long id, String nom, String numeroInventaire, Categorie categorie, boolean actif, boolean disponible, Long empruntEnCoursId) {

    public static MaterielDTO from(Materiel materiel, Emprunt emprunt) {
        boolean enCours = emprunt != null;
        Long empruntId = null;

        if (enCours) {
            empruntId = emprunt.getId();
        }

        return new MaterielDTO(
            materiel.getId(),
            materiel.getNom(),
            materiel.getNumeroInventaire(),
            materiel.getCategorie(),
            materiel.isActif(),
            materiel.isActif() && !enCours,
            empruntId
        );
    }
}
