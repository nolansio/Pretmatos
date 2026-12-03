package fr.lafabrique.pretmatos.service;

import fr.lafabrique.pretmatos.depot.MaterielRepository;
import fr.lafabrique.pretmatos.domaine.Categorie;
import fr.lafabrique.pretmatos.domaine.Materiel;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
@Transactional(readOnly = true)
public class MaterielService {

    private final MaterielRepository materielRepository;

    public MaterielService(MaterielRepository materielRepository) {
        this.materielRepository = materielRepository;
    }

    @Transactional
    public List<Materiel> getAll() {
        return materielRepository.findAllByActifTrue();
    }

    @Transactional
    public Materiel get(Long id) {
        Materiel materiel = materielRepository.findById(id).orElse(null);

        if (materiel == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Matériel introuvable");
        }

        return materiel;
    }

    @Transactional
    public Materiel nouveau(String nom, String numeroInventaire, Categorie categorie) {
        if (materielRepository.existsByNumeroInventaire(numeroInventaire)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Numéro d'inventaire déjà existant");
        }

        Materiel materiel = new Materiel(nom, numeroInventaire, categorie);
        materielRepository.save(materiel);

        return materiel;
    }

    @Transactional
    public void inactif(Long id) {
        Materiel materiel = this.get(id);

        materiel.setActif(false);

        materielRepository.save(materiel);
    }
}
