package job.repository;

import job.domain.Secteur;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.*;

/**
 * Spring Data JPA repository for the Secteur entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SecteurRepository extends JpaRepository<Secteur, Long> {
    Optional<Secteur> findByNom(String nom);
    Optional<Secteur> findByNomIgnoreCase(String nom);

    // Pour vérifier les secteurs d'une entreprise
    @Query("SELECT s FROM Secteur s JOIN s.entreprises e WHERE e.email = :email")
    List<Secteur> findByEntrepriseEmail(@Param("email") String email);

}
