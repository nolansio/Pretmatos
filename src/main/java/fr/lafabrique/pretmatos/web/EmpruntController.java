package fr.lafabrique.pretmatos.web;

import fr.lafabrique.pretmatos.service.EmpruntService;
import fr.lafabrique.pretmatos.service.MaterielService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Clock;
import java.time.LocalDate;


@Controller
@RequestMapping("/emprunts")
public class EmpruntController {

    private final EmpruntService empruntService;
    private final MaterielService materielService;
    private final Clock clock;

    public EmpruntController(EmpruntService empruntService, MaterielService materielService, Clock clock) {
        this.empruntService = empruntService;
        this.materielService = materielService;
        this.clock = clock;
    }

    @GetMapping({"", "/"})
    public String emprunts() {
        return "redirect:/emprunts/nouveau";
    }

    @GetMapping("/nouveau")
    public String nouveau(@RequestParam(required = false) Long materielId, Model model) {
        EmpruntForm empruntForm = new EmpruntForm();
        empruntForm.setDateEmprunt(LocalDate.now(clock));

        if (materielId != null) {
            empruntForm.setMaterielId(materielId);
        }

        model.addAttribute("form", empruntForm);
        model.addAttribute("materiels", materielService.getAll());

        return "emprunts";
    }

    @PostMapping
    public String emprunter(@Valid @ModelAttribute("form") EmpruntForm empruntForm, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("materiels", materielService.getAll());

            return "emprunts";
        }

        try {
            empruntService.emprunter(
                empruntForm.getMaterielId(),
                empruntForm.getEmprunteur().strip(),
                empruntForm.getDateEmprunt(),
                empruntForm.getDateRetourPrevue()
            );

        } catch (ResponseStatusException e) {
            String reason = "";

            if (e.getReason() != null) {
                reason = e.getReason();
            }

            bindingResult.reject("rule", reason);
            model.addAttribute("materiels", materielService.getAll());

            return "emprunts";
        }

        redirectAttributes.addFlashAttribute("success", "Emprunt enregistré");

        return "redirect:/materiels";
    }

    @PostMapping("/{id}/retour")
    public String retour(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            empruntService.retourner(id);
            redirectAttributes.addFlashAttribute("success", "Retour enregistré");
        } catch (ResponseStatusException e) {
            redirectAttributes.addFlashAttribute("error", e.getReason());
        }

        return "redirect:/materiels";
    }
}
