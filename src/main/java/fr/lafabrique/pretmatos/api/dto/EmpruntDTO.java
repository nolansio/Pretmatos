package fr.lafabrique.pretmatos.api.dto;

import fr.lafabrique.pretmatos.domaine.Emprunt;

import java.time.LocalDate;

public record EmpruntDTO(Long id, Long materielId, String materiel, String emprunteur, LocalDate dateEmprunt, LocalDate dateRetourPrevue, LocalDate dateRetour) {

    public static EmpruntDTO from(Emprunt emprunt) {
        return new EmpruntDTO(
            emprunt.getId(),
            emprunt.getMateriel().getId(),
            emprunt.getMateriel().getNom(),
            emprunt.getEmprunteur(),
            emprunt.getDateEmprunt(),
            emprunt.getDateRetourPrevue(),
            emprunt.getDateRetour()
        );
    }
}
