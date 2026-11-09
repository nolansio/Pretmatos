package fr.lafabrique.pretmatos.service;

import fr.lafabrique.pretmatos.depot.EmpruntRepository;
import fr.lafabrique.pretmatos.depot.MaterielRepository;
import fr.lafabrique.pretmatos.domaine.Categorie;
import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class EmpruntServiceTest {

    @Mock
    private EmpruntRepository empruntRepository;

    @Mock
    private MaterielRepository materielRepository;

    private EmpruntService empruntService;
    private Materiel camera;

    @BeforeEach
    void setUp() {
        Clock fixedClock = Clock.fixed(Instant.parse("2026-11-16T10:00:00Z"), ZoneOffset.UTC);

        empruntService = new EmpruntService(empruntRepository, materielRepository, fixedClock);
        empruntService.dureeMaxJours = 14;

        camera = new Materiel("Caméra Sony ZV-E10", "CAM-001", Categorie.VIDEO);
        camera.setActif(true);
    }

    @Test
    void refuseQuandDureeSuperieureA14Jours() {
        LocalDate debut = LocalDate.of(2026, 11, 16);
        LocalDate fin = LocalDate.of(2026, 12, 1);

        when(materielRepository.findById(3L)).thenReturn(Optional.of(camera));

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> empruntService.emprunter(3L, "Karim Benali", debut, fin)
        );

        assertEquals(422, exception.getStatusCode().value());
    }

    @Test
    void refuseQuandMaterielDejaEmprunte() {
        LocalDate debut = LocalDate.of(2026, 11, 16);
        LocalDate fin = LocalDate.of(2026, 11, 20);

        when(materielRepository.findById(3L)).thenReturn(Optional.of(camera));
        when(empruntRepository.existsByMaterielAndDateRetourIsNull(camera)).thenReturn(true);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> empruntService.emprunter(3L, "Karim Benali", debut, fin)
        );

        assertEquals(409, exception.getStatusCode().value());
    }

    @Test
    void accepteEmpruntValide() {
        LocalDate debut = LocalDate.of(2026, 11, 16);
        LocalDate fin = LocalDate.of(2026, 11, 30);

        when(materielRepository.findById(3L)).thenReturn(Optional.of(camera));
        when(empruntRepository.existsByMaterielAndDateRetourIsNull(camera)).thenReturn(false);
        when(empruntRepository.save(any(Emprunt.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Emprunt resultat = empruntService.emprunter(3L, "Karim Benali", debut, fin);

        assertEquals("Karim Benali", resultat.getEmprunteur());
        assertEquals(fin, resultat.getDateRetourPrevue());
    }

    @Test
    void enregistreDateRetourAvecHorlogeFixe() {
        Clock horlogeFixe = Clock.fixed(
            LocalDate.of(2026, 11, 29).atStartOfDay(ZoneId.of("Europe/Paris")).toInstant(),
            ZoneId.of("Europe/Paris")
        );

        EmpruntService serviceAvecHorloge = new EmpruntService(empruntRepository, materielRepository, horlogeFixe);

        Materiel materiel = new Materiel("Caméra Sony", "CAM-001", Categorie.VIDEO);
        Emprunt emprunt = new Emprunt(materiel, "Alice", LocalDate.of(2026, 11, 20), LocalDate.of(2026, 11, 30));

        when(empruntRepository.findById(1L)).thenReturn(Optional.of(emprunt));
        when(empruntRepository.save(emprunt)).thenReturn(emprunt);

        Emprunt resultat = serviceAvecHorloge.retourner(1L);

        assertEquals(LocalDate.of(2026, 11, 29), resultat.getDateRetour());
    }
}
