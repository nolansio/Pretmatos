package fr.lafabrique.pretmatos.web;

import fr.lafabrique.pretmatos.domaine.Categorie;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import fr.lafabrique.pretmatos.service.EmpruntService;
import fr.lafabrique.pretmatos.service.MaterielService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/materiels")
public class MaterielController {

    private final MaterielService materielService;
    private final EmpruntService empruntService;

    public MaterielController(MaterielService materielService, EmpruntService empruntService) {
        this.materielService = materielService;
        this.empruntService = empruntService;
    }

    @GetMapping("")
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

        return "materiels";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        MaterielForm materielForm = new MaterielForm();

        model.addAttribute("form", materielForm);
        model.addAttribute("categories", Categorie.values());

        return "new-materiel";
    }

    @PostMapping("")
    public String creer(@Valid @ModelAttribute("form") MaterielForm materielForm, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", Categorie.values());

            return "new-materiel";
        }

        try {
            materielService.nouveau(
                materielForm.getNom().strip(),
                materielForm.getNumeroInventaire().strip(),
                materielForm.getCategorie()
            );

        } catch (ResponseStatusException e) {
            String reason = "";

            if (e.getReason() != null) {
                reason = e.getReason();
            }

            bindingResult.reject("rule", reason);
            model.addAttribute("categories", Categorie.values());

            return "new-materiel";
        }

        redirectAttributes.addFlashAttribute("success", "Matériel enregistré");

        return "redirect:/materiels";
    }
}
