package job.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import job.domain.Offre;
import job.domain.Entreprise;

@Repository
public interface OffreRepository extends OffreRepositoryWithBagRelationships, JpaRepository<Offre, Long>, JpaSpecificationExecutor<Offre> {

    // === MÉTHODES AVEC EAGER RELATIONSHIPS ===
    default Page<Offre> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAll(pageable));
    }

    default List<Offre> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAll());
    }

    default Optional<Offre> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findById(id));
    }

    // === VÉRIFICATION SIMPLIFIÉE - TITRE SEULEMENT ===
    boolean existsByTitreIgnoreCase(String titre);
    
    // === MÉTHODES EXISTANTES ===
    List<Offre> findByEntreprise(Entreprise entreprise);
    
    Page<Offre> findByEntrepriseIdAndDateExpirationGreaterThanEqual(Long entrepriseId, LocalDate date, Pageable pageable);
    
    Page<Offre> findByEntrepriseIdAndDateExpirationLessThan(Long entrepriseId, LocalDate date, Pageable pageable);

    // === OFFRES NON EXPIRÉES ===
    @Query("SELECT o FROM Offre o WHERE o.dateExpiration IS NULL OR o.dateExpiration >= :today")
    Page<Offre> findAllNonExpired(@Param("today") LocalDate today, Pageable pageable);

    @Query("SELECT o FROM Offre o WHERE o.dateExpiration IS NULL OR o.dateExpiration >= :today ORDER BY o.datePublication DESC")
    Page<Offre> findLatestNonExpired(@Param("today") LocalDate today, Pageable pageable);
}