package job.service;

import java.util.List;
import java.util.Optional;
import job.service.dto.CandidatureDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link job.domain.Candidature}.
 */
public interface CandidatureService {
    
    // Méthodes CRUD standards
    CandidatureDTO save(CandidatureDTO candidatureDTO);
    CandidatureDTO update(CandidatureDTO candidatureDTO);
    Optional<CandidatureDTO> partialUpdate(CandidatureDTO candidatureDTO);
    Page<CandidatureDTO> findAll(Pageable pageable);
    Optional<CandidatureDTO> findOne(Long id);
    void delete(Long id);
    
    // Méthodes métier spécifiques
    
    /**
     * Un candidat postule à une offre (vérification unicité)
     * @param candidatId ID du candidat
     * @param offreId ID de l'offre
     * @param cv Chemin/contenu du CV
     * @param lettreMotivation Lettre de motivation (optionnelle)
     * @return La candidature créée
     * @throws IllegalStateException Si le candidat a déjà candidaté pour cette offre
     */
    CandidatureDTO postuler(Long candidatId, Long offreId, String cv, String lettreMotivation);
    
    /**
     * Obtenir toutes les candidatures pour une offre donnée (pour l'entreprise)
     * @param offreId ID de l'offre
     * @return Liste des candidatures
     */
    List<CandidatureDTO> getCandidaturesByOffre(Long offreId);
    
    /**
     * Obtenir les candidatures d'un candidat
     * @param candidatId ID du candidat
     * @return Liste des candidatures du candidat
     */
    List<CandidatureDTO> getCandidaturesByCandidat(Long candidatId);
}