package fr.lafabrique.pretmatos.depot;

import fr.lafabrique.pretmatos.domaine.Emprunt;
import fr.lafabrique.pretmatos.domaine.Materiel;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {

    @Override
    @NonNull
    @EntityGraph(attributePaths = "materiel")
    List<Emprunt> findAll();

    @EntityGraph(attributePaths = "materiel")
    Optional<Emprunt> findByMaterielAndDateRetourIsNull(Materiel materiel);

    boolean existsByMaterielAndDateRetourIsNull(Materiel materiel);
}
