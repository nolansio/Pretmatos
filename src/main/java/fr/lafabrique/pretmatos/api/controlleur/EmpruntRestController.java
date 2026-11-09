package fr.lafabrique.pretmatos.api.controlleur;

import fr.lafabrique.pretmatos.api.dto.EmpruntCreateDTO;
import fr.lafabrique.pretmatos.api.dto.EmpruntDTO;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.service.EmpruntService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;


@RestController
@RequestMapping("/api/emprunts")
class EmpruntRestController {

    private final EmpruntService empruntService;

    public EmpruntRestController(EmpruntService empruntService) {
        this.empruntService = empruntService;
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
}
