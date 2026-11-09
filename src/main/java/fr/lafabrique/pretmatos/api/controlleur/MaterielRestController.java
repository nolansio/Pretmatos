package fr.lafabrique.pretmatos.api.controlleur;

import fr.lafabrique.pretmatos.api.dto.MaterielDTO;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import fr.lafabrique.pretmatos.service.EmpruntService;
import fr.lafabrique.pretmatos.service.MaterielService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/materiels")
class MaterielRestController {

    private final MaterielService materielService;
    private final EmpruntService empruntService;

    public MaterielRestController(MaterielService materielService, EmpruntService empruntService) {
        this.materielService = materielService;
        this.empruntService = empruntService;
    }

    @GetMapping
    public List<MaterielDTO> getAll(@RequestParam(required = false) Boolean disponible) {
        List<MaterielDTO> materielDTOs = materielService.getAll().stream().map(this::toDTO).toList();

        if (disponible == null) {
            return materielDTOs;
        }

        return materielDTOs.stream().filter((materielDTO) -> materielDTO.disponible() == disponible).toList();
    }

    @GetMapping("/{id}")
    public MaterielDTO get(@PathVariable Long id) {
        Materiel materiel = materielService.get(id);

        return this.toDTO(materiel);
    }

    private MaterielDTO toDTO(Materiel materiel) {
        Emprunt empruntEnCours = empruntService.getByMateriel(materiel);

        return MaterielDTO.from(materiel, empruntEnCours);
    }
}
