package job.service;

import java.util.Optional;
import job.service.dto.EntrepriseDTO;
import job.service.dto.OffreDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link job.domain.Entreprise}.
 */
public interface EntrepriseService {
    EntrepriseDTO save(EntrepriseDTO entrepriseDTO);
    EntrepriseDTO update(EntrepriseDTO entrepriseDTO);
    Optional<EntrepriseDTO> partialUpdate(EntrepriseDTO entrepriseDTO);
    Page<EntrepriseDTO> findAll(Pageable pageable);
    Page<EntrepriseDTO> findAllWithEagerRelationships(Pageable pageable);
    Optional<EntrepriseDTO> findOne(Long id);
    void delete(Long id);

    /**
     * Récupère les offres non expirées (en cours) d'une entreprise.
     */
    Page<OffreDTO> getOffresEnCours(Long entrepriseId, Pageable pageable);

    /**
     * Récupère les offres expirées (historique) d'une entreprise.
     */
    Page<OffreDTO> getHistoriqueOffres(Long entrepriseId, Pageable pageable);
    
}
