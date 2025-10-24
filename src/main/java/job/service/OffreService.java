package job.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import job.service.dto.OffreDTO;
import job.service.critere.CritereRechercheOffres;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OffreService {

    OffreDTO createOffre(OffreDTO offreDTO, String entrepriseEmail);
    OffreDTO save(OffreDTO offreDTO);
    OffreDTO update(OffreDTO offreDTO);
    Optional<OffreDTO> partialUpdate(OffreDTO offreDTO);

    Page<OffreDTO> findAll(Pageable pageable);
    Page<OffreDTO> findAllWithEagerRelationships(Pageable pageable);
    Optional<OffreDTO> findOne(Long id);
    void delete(Long id);

    
    // Méthodes spécifiques
    Page<OffreDTO> getAllOffresNonExpirees(Pageable pageable);
    List<OffreDTO> getLatestOffresNonExpirees(int size, LocalDate today);
    Page<OffreDTO> rechercheParCriterePourCandidat(CritereRechercheOffres criteria, Pageable pageable);
    Page<OffreDTO> rechercheParCriterePourEntreprise(CritereRechercheOffres criteria, Long entrepriseId,
            Pageable pageable);
    

}
