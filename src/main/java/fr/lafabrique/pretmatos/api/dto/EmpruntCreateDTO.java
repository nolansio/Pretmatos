package fr.lafabrique.pretmatos.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;


public record EmpruntCreateDTO(
    @NotNull Long materielId,
    @NotBlank @Size(max = 80) String emprunteur,
    @NotNull LocalDate dateEmprunt,
    @NotNull LocalDate dateRetourPrevue
) {
    // Nothing
}
