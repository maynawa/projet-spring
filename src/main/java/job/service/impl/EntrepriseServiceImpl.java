package job.service.impl;

import java.util.Optional;
import job.domain.Entreprise;
import java.time.LocalDate;
import job.domain.Offre;
import job.repository.OffreRepository;
import job.service.dto.OffreDTO;
import job.service.mapper.OffreMapper;

import job.repository.EntrepriseRepository;
import job.service.EntrepriseService;
import job.service.dto.EntrepriseDTO;
import job.service.mapper.EntrepriseMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link job.domain.Entreprise}.
 */
@Service
@Transactional
public class EntrepriseServiceImpl implements EntrepriseService {

    private static final Logger LOG = LoggerFactory.getLogger(EntrepriseServiceImpl.class);

    private final EntrepriseRepository entrepriseRepository;

    private final EntrepriseMapper entrepriseMapper;

    private final OffreRepository offreRepository;
    private final OffreMapper offreMapper;

    public EntrepriseServiceImpl(
            EntrepriseRepository entrepriseRepository,
            EntrepriseMapper entrepriseMapper,
            OffreRepository offreRepository,
            OffreMapper offreMapper) {
        this.entrepriseRepository = entrepriseRepository;
        this.entrepriseMapper = entrepriseMapper;
        this.offreRepository = offreRepository;
        this.offreMapper = offreMapper;
    }

    @Override
    public EntrepriseDTO save(EntrepriseDTO entrepriseDTO) {
        LOG.debug("Request to save Entreprise : {}", entrepriseDTO);
        Entreprise entreprise = entrepriseMapper.toEntity(entrepriseDTO);
        entreprise = entrepriseRepository.save(entreprise);
        return entrepriseMapper.toDto(entreprise);
    }

    @Override
    public EntrepriseDTO update(EntrepriseDTO entrepriseDTO) {
        LOG.debug("Request to update Entreprise : {}", entrepriseDTO);
        Entreprise entreprise = entrepriseMapper.toEntity(entrepriseDTO);
        entreprise = entrepriseRepository.save(entreprise);
        return entrepriseMapper.toDto(entreprise);
    }

    @Override
    public Optional<EntrepriseDTO> partialUpdate(EntrepriseDTO entrepriseDTO) {
        LOG.debug("Request to partially update Entreprise : {}", entrepriseDTO);

        return entrepriseRepository
            .findById(entrepriseDTO.getId())
            .map(existingEntreprise -> {
                entrepriseMapper.partialUpdate(existingEntreprise, entrepriseDTO);

                return existingEntreprise;
            })
            .map(entrepriseRepository::save)
            .map(entrepriseMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EntrepriseDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Entreprises");
        return entrepriseRepository.findAll(pageable).map(entrepriseMapper::toDto);
    }

    @Override
    public Page<EntrepriseDTO> findAllWithEagerRelationships(Pageable pageable) {
        Page<Entreprise> entreprises = entrepriseRepository.findAll(pageable);
        entreprises = entrepriseRepository.fetchBagRelationships(entreprises);
        return entreprises.map(entrepriseMapper::toDto);
    }


    @Override
    @Transactional(readOnly = true)
    public Optional<EntrepriseDTO> findOne(Long id) {
        LOG.debug("Request to get Entreprise : {}", id);
        return entrepriseRepository.findOneWithEagerRelationships(id).map(entrepriseMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Entreprise : {}", id);
        entrepriseRepository.deleteById(id);
    }

    @Override
    public Page<OffreDTO> getOffresEnCours(Long entrepriseId, Pageable pageable) {
        LocalDate today = LocalDate.now();

        // Récupérer les offres non expirées
        Page<Offre> offresEnCours = offreRepository
            .findByEntrepriseIdAndDateExpirationGreaterThanEqual(entrepriseId, today, pageable);

        return offresEnCours.map(offreMapper::toDto);
    }

    @Override
    public Page<OffreDTO> getHistoriqueOffres(Long entrepriseId, Pageable pageable) {
        LocalDate today = LocalDate.now();

        // Récupérer les offres de l'entreprise dont la date d'expiration est < aujourd'hui
        Page<Offre> offresExpirees = offreRepository.findByEntrepriseIdAndDateExpirationLessThan(
            entrepriseId, today, pageable
        );

        // Mapper vers DTO
        return offresExpirees.map(offreMapper::toDto);
    }

}
