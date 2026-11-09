package fr.lafabrique.pretmatos.service;

import fr.lafabrique.pretmatos.depot.EmpruntRepository;
import fr.lafabrique.pretmatos.depot.MaterielRepository;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
@Transactional(readOnly = true)
public class EmpruntService {

    private final EmpruntRepository empruntRepository;
    private final MaterielRepository materielRepository;
    private final Clock clock;

    @Value("${pretmatos.emprunts.duree-max-jours:14}")
    int dureeMaxJours;

    public EmpruntService(EmpruntRepository empruntRepository, MaterielRepository materielRepository, Clock clock) {
        this.empruntRepository = empruntRepository;
        this.materielRepository = materielRepository;
        this.clock = clock;
    }

    @Transactional
    public List<Emprunt> getAll() {
        return empruntRepository.findAll();
    }

    @Transactional
    public Emprunt get(Long id) {
        Emprunt emprunt = empruntRepository.findById(id).orElse(null);

        if (emprunt == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Emprunt introuvable");
        }

        return emprunt;
    }

    public Emprunt getByMateriel(Materiel materiel) {
        return empruntRepository.findByMaterielAndDateRetourIsNull(materiel).orElse(null);
    }

    @Transactional
    public Emprunt emprunter(Long materielId, String emprunteur, LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        Materiel materiel = materielRepository.findById(materielId).orElse(null);

        if (materiel == null || !materiel.isActif()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Matériel introuvable");
        }

        if (dateEmprunt.isAfter(dateRetourPrevue)) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "La date d'emprunt ne doit pas être supérieur à la date de retour prévue");
        }

        if (ChronoUnit.DAYS.between(dateEmprunt, dateRetourPrevue) > dureeMaxJours) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "Le matériel ne doit pas être emprunté plus de 14 jours");
        }

        if (empruntRepository.existsByMaterielAndDateRetourIsNull(materiel)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Matériel déjà emprunté");
        }

        Emprunt emprunt = new Emprunt(materiel, emprunteur, dateEmprunt, dateRetourPrevue);
        empruntRepository.save(emprunt);

        return emprunt;
    }

    @Transactional
    public Emprunt retourner(Long id) {
        Emprunt emprunt = this.get(id);

        if (emprunt.getDateRetour() != null) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT, "Emprunt déjà rendu");
        }

        emprunt.setDateRetour(LocalDate.now(clock));
        empruntRepository.save(emprunt);

        return emprunt;
    }
}
