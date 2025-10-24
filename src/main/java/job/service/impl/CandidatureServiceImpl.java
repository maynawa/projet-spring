package job.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import job.domain.Candidat;
import job.domain.Candidature;
import job.domain.Entreprise;
import job.domain.Offre;
import job.repository.CandidatRepository;
import job.repository.CandidatureRepository;
import job.repository.OffreRepository;
import job.service.CandidatureService;
import job.service.dto.CandidatureDTO;
import job.service.mapper.CandidatureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link job.domain.Candidature}.
 */
@Service
@Transactional
public class CandidatureServiceImpl implements CandidatureService {

    private static final Logger LOG = LoggerFactory.getLogger(CandidatureServiceImpl.class);

    private final CandidatureRepository candidatureRepository;
    private final CandidatureMapper candidatureMapper;
    private final CandidatRepository candidatRepository;
    private final OffreRepository offreRepository;

    public CandidatureServiceImpl(
        CandidatureRepository candidatureRepository,
        CandidatureMapper candidatureMapper,
        CandidatRepository candidatRepository,
        OffreRepository offreRepository
    ) {
        this.candidatureRepository = candidatureRepository;
        this.candidatureMapper = candidatureMapper;
        this.candidatRepository = candidatRepository;
        this.offreRepository = offreRepository;
    }

    // Méthodes CRUD standards
    @Override
    public CandidatureDTO save(CandidatureDTO candidatureDTO) {
        LOG.debug("Request to save Candidature : {}", candidatureDTO);
        Candidature candidature = candidatureMapper.toEntity(candidatureDTO);
        candidature = candidatureRepository.save(candidature);
        return candidatureMapper.toDto(candidature);
    }

    @Override
    public CandidatureDTO update(CandidatureDTO candidatureDTO) {
        LOG.debug("Request to update Candidature : {}", candidatureDTO);
        Candidature candidature = candidatureMapper.toEntity(candidatureDTO);
        candidature = candidatureRepository.save(candidature);
        return candidatureMapper.toDto(candidature);
    }

    @Override
    public Optional<CandidatureDTO> partialUpdate(CandidatureDTO candidatureDTO) {
        LOG.debug("Request to partially update Candidature : {}", candidatureDTO);
        return candidatureRepository
            .findById(candidatureDTO.getId())
            .map(existingCandidature -> {
                candidatureMapper.partialUpdate(existingCandidature, candidatureDTO);
                return existingCandidature;
            })
            .map(candidatureRepository::save)
            .map(candidatureMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CandidatureDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Candidatures");
        return candidatureRepository.findAll(pageable).map(candidatureMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CandidatureDTO> findOne(Long id) {
        LOG.debug("Request to get Candidature : {}", id);
        return candidatureRepository.findById(id).map(candidatureMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Candidature : {}", id);
        candidatureRepository.deleteById(id);
    }

    // Méthodes métier spécifiques

    @Override
    public CandidatureDTO postuler(Long candidatId, Long offreId, String cv, String lettreMotivation) {
        LOG.debug("Request to postuler - Candidat: {}, Offre: {}", candidatId, offreId);
        
        // Vérifier si le candidat a déjà candidaté pour cette offre
        if (candidatureRepository.existsByCandidatIdAndOffreId(candidatId, offreId)) {
            throw new IllegalStateException("Ce candidat a déjà candidaté pour cette offre");
        }
        
        // Récupérer les entités
        Candidat candidat = candidatRepository.findById(candidatId)
            .orElseThrow(() -> new IllegalArgumentException("Candidat introuvable avec l'ID: " + candidatId));
        
        Offre offre = offreRepository.findById(offreId)
            .orElseThrow(() -> new IllegalArgumentException("Offre introuvable avec l'ID: " + offreId));
        
        Entreprise entreprise = offre.getEntreprise();
        if (entreprise == null) {
            throw new IllegalStateException("L'offre n'est associée à aucune entreprise");
        }
        
        // Créer la candidature
        Candidature candidature = new Candidature();
        candidature.setCv(cv);
        candidature.setLettreMotivation(lettreMotivation);
        candidature.setDateCandidature(LocalDate.now());
        candidature.setCandidat(candidat);
        candidature.setOffre(offre);
        candidature.setEntreprise(entreprise);
        
        // Sauvegarder
        candidature = candidatureRepository.save(candidature);
        LOG.info("Candidature créée avec succès - ID: {}", candidature.getId());
        
        return candidatureMapper.toDto(candidature);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CandidatureDTO> getCandidaturesByOffre(Long offreId) {
        LOG.debug("Request to get candidatures for offre: {}", offreId);
        return candidatureRepository.findByOffreIdOrderByDateCandidatureDesc(offreId)
            .stream()
            .map(candidatureMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CandidatureDTO> getCandidaturesByCandidat(Long candidatId) {
        LOG.debug("Request to get candidatures for candidat: {}", candidatId);
        return candidatureRepository.findByCandidatIdOrderByDateCandidatureDesc(candidatId)
            .stream()
            .map(candidatureMapper::toDto)
            .collect(Collectors.toList());
    }
}