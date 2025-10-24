package job.repository;

import job.domain.Candidature;
import org.springframework.data.domain.Page;           
import org.springframework.data.domain.Pageable; 
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.*;

/**
 * Spring Data JPA repository for the Candidature entity.
 */
@Repository
public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    
    /**
     * Vérifier si un candidat a déjà candidaté pour une offre donnée
     */
    @Query("SELECT COUNT(c) > 0 FROM Candidature c WHERE c.candidat.id = :candidatId AND c.offre.id = :offreId")
    boolean existsByCandidatIdAndOffreId(@Param("candidatId") Long candidatId, @Param("offreId") Long offreId);
    
    /**
     * Obtenir toutes les candidatures pour une offre donnée (pour l'entreprise)
     */
    @Query("SELECT c FROM Candidature c WHERE c.offre.id = :offreId ORDER BY c.dateCandidature DESC")
    List<Candidature> findByOffreIdOrderByDateCandidatureDesc(@Param("offreId") Long offreId);
    
    /**
     * Obtenir les candidatures d'un candidat spécifique
     */
    @Query("SELECT c FROM Candidature c WHERE c.candidat.id = :candidatId ORDER BY c.dateCandidature DESC")
    List<Candidature> findByCandidatIdOrderByDateCandidatureDesc(@Param("candidatId") Long candidatId);
    // Compter
    long countByOffreId(Long offreId);
    long countByCandidatId(Long candidatId);
    long countByEntrepriseId(Long entrepriseId);

    // Vérifier l'existence
    boolean existsByOffreIdAndCandidatId(Long offreId, Long candidatId);

    // Trouver avec pagination
    Page<Candidature> findByOffreId(Long offreId, Pageable pageable);
    Page<Candidature> findByCandidatId(Long candidatId, Pageable pageable);
    Page<Candidature> findByEntrepriseId(Long entrepriseId, Pageable pageable);
}