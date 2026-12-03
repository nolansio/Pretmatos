package fr.lafabrique.pretmatos.api.controlleur;

import fr.lafabrique.pretmatos.api.dto.EmpruntCreateDTO;
import fr.lafabrique.pretmatos.api.dto.EmpruntDTO;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.service.EmpruntService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/emprunts")
class EmpruntRestController {

    private final EmpruntService empruntService;

    public EmpruntRestController(EmpruntService empruntService) {
        this.empruntService = empruntService;
    }

    @GetMapping
    public List<EmpruntDTO> getAll(@RequestParam(required = false) String emprunteur) {
        List<EmpruntDTO> empruntDTOs = empruntService.getAll().stream().map(this::toDTO).toList();

        if (emprunteur == null) {
            return empruntDTOs;
        }

        return empruntDTOs.stream().filter(
            empruntDTO -> empruntDTO.emprunteur().equalsIgnoreCase(emprunteur)
        ).toList().reversed();
    }

    @PostMapping
    public ResponseEntity<EmpruntDTO> emprunter(@Valid @RequestBody EmpruntCreateDTO request) {
        Emprunt emprunt = empruntService.emprunter(
            request.materielId(),
            request.emprunteur(),
            request.dateEmprunt(),
            request.dateRetourPrevue()
        );

        EmpruntDTO response = EmpruntDTO.from(emprunt);
        URI location = URI.create("/api/emprunts/" + emprunt.getId());

        return ResponseEntity.created(location).body(response);
    }

    @PostMapping("/{id}/retour")
    public EmpruntDTO retour(@PathVariable Long id) {
        Emprunt emprunt = empruntService.retourner(id);

        return EmpruntDTO.from(emprunt);
    }

    private EmpruntDTO toDTO(Emprunt emprunt) {
        return EmpruntDTO.from(emprunt);
    }
}
