package fr.lafabrique.pretmatos.web;

import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import fr.lafabrique.pretmatos.service.EmpruntService;
import fr.lafabrique.pretmatos.service.MaterielService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
public class MaterielController {

    private final MaterielService materielService;
    private final EmpruntService empruntService;

    public MaterielController(MaterielService materielService, EmpruntService empruntService) {
        this.materielService = materielService;
        this.empruntService = empruntService;
    }

    @GetMapping({"", "/"})
    public String accueil() {
        return "redirect:/materiels";
    }

    @GetMapping({"/materiels"})
    public String materiels(Model model) {
        List<Materiel> materiels = materielService.getAll();
        Map<Long, Emprunt> emprunts = new HashMap<>();

        for (Materiel materiel : materiels) {
            Emprunt emprunt = empruntService.getByMateriel(materiel);

            if (emprunt != null) {
                emprunts.put(materiel.getId(), emprunt);
            }
        }

        model.addAttribute("materiels", materiels);
        model.addAttribute("emprunts", emprunts);

        return "index";
    }
}
