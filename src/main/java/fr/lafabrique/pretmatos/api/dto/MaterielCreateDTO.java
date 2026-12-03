package fr.lafabrique.pretmatos.api.dto;

import fr.lafabrique.pretmatos.domaine.Categorie;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record MaterielCreateDTO(
    @NotNull @Size(max = 80) String nom,
    @NotBlank @Size(max = 20) String numeroInventaire,
    @NotNull Categorie categorie
) {
    // Nothing
}
