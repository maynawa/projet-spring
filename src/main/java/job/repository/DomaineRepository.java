package job.repository;

import job.domain.Domaine;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;
/**
 * Spring Data JPA repository for the Domaine entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DomaineRepository extends JpaRepository<Domaine, Long> {
    Optional<Domaine> findByNom(String nom);
    Optional<Domaine> findByNomIgnoreCase(String nom);

    // Pour vérifier les domaines d'une entreprise
    @Query("SELECT d FROM Domaine d JOIN d.entreprises e WHERE e.email = :email")
    List<Domaine> findByEntrepriseEmail(@Param("email") String email);

}
