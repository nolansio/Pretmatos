package fr.lafabrique.pretmatos.depot;

import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {

    @EntityGraph(attributePaths = "materiel")
    Optional<Emprunt> findByMaterielAndDateRetourIsNull(Materiel materiel);
    boolean existsByMaterielAndDateRetourIsNull(Materiel materiel);
}
