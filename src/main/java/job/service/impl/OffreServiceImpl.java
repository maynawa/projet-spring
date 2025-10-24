package job.service.impl;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

import job.domain.Domaine;
import job.domain.Entreprise;
import job.domain.Secteur;
import job.domain.Offre;
import job.repository.DomaineRepository;
import job.repository.EntrepriseRepository;
import job.repository.SecteurRepository;
import job.repository.OffreRepository;
import job.service.OffreService;
import job.service.critere.CritereRechercheOffres;
import job.service.critere.OffreSpecification;
import job.service.dto.OffreDTO;
import job.service.mapper.OffreMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OffreServiceImpl implements OffreService {

    private static final Logger LOG = LoggerFactory.getLogger(OffreServiceImpl.class);

    private final OffreRepository offreRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final DomaineRepository domaineRepository;
    private final SecteurRepository secteurRepository;
    private final OffreMapper offreMapper;

    public OffreServiceImpl(OffreRepository offreRepository,
                            EntrepriseRepository entrepriseRepository,
                            DomaineRepository domaineRepository,
                            SecteurRepository secteurRepository,
                            OffreMapper offreMapper) {
        this.offreRepository = offreRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.domaineRepository = domaineRepository;
        this.secteurRepository = secteurRepository;
        this.offreMapper = offreMapper;
    }

    @Override
    public OffreDTO save(OffreDTO offreDTO) {
        LOG.debug("Request to save Offre : {}", offreDTO);
        Offre offre = offreMapper.toEntity(offreDTO);
        return offreMapper.toDto(offreRepository.save(offre));
    }

    @Override
    public OffreDTO createOffre(OffreDTO offreDTO, String entrepriseEmail) {
        Entreprise entreprise = entrepriseRepository.findByEmail(entrepriseEmail)
                .orElseThrow(() -> new RuntimeException("Entreprise non trouvée"));

        // VÉRIFICATION SIMPLIFIÉE - TITRE SEULEMENT
        if (offreDTO.getTitre() == null || offreDTO.getTitre().trim().isEmpty()) {
            throw new RuntimeException("Le titre de l'offre est obligatoire");
        }

        String titreNormalise = offreDTO.getTitre().trim();
        
        // Vérification par titre seulement (insensible à la casse)
        boolean titreExisteDeja = offreRepository.existsByTitreIgnoreCase(titreNormalise);
        
        if (titreExisteDeja) {
            throw new RuntimeException("Une offre avec le titre '" + titreNormalise + "' existe déjà. Les titres doivent être uniques.");
        }

        Offre offre = offreMapper.toEntity(offreDTO);
        offre.setEntreprise(entreprise);
        offre.setTitre(titreNormalise);

        // Filtrage domaines
        Set<Domaine> domainesEntreprise = entreprise.getDomaines() != null ? entreprise.getDomaines() : new HashSet<>();
        Set<Domaine> domainesFiltres = new HashSet<>();
        if (offreDTO.getNomsDomaines() != null) {
            domainesFiltres = domainesEntreprise.stream()
                    .filter(d -> offreDTO.getNomsDomaines().contains(d.getNom()))
                    .collect(Collectors.toSet());
        }
        offre.setDomaines(domainesFiltres);

        // Filtrage secteurs
        Set<Secteur> secteursEntreprise = entreprise.getSecteurs() != null ? entreprise.getSecteurs() : new HashSet<>();
        Set<Secteur> secteursFiltres = new HashSet<>();
        if (offreDTO.getNomsSecteurs() != null) {
            secteursFiltres = secteursEntreprise.stream()
                    .filter(s -> offreDTO.getNomsSecteurs().contains(s.getNom()))
                    .collect(Collectors.toSet());
        }
        offre.setSecteurs(secteursFiltres);

        // Date publication
        if (offre.getDatePublication() == null) {
            offre.setDatePublication(LocalDate.now());
        }

        LOG.debug("Création d'offre '{}' avec {} domaines et {} secteurs pour l'entreprise '{}'",
                titreNormalise, domainesFiltres.size(), secteursFiltres.size(), entreprise.getEmail());

        Offre offreSauvegardee = offreRepository.save(offre);
        return offreMapper.toDto(offreSauvegardee);
    }

    @Override
    public OffreDTO update(OffreDTO offreDTO) {
        LOG.debug("Request to update Offre : {}", offreDTO);
        Offre offre = offreMapper.toEntity(offreDTO);
        return offreMapper.toDto(offreRepository.save(offre));
    }

    @Override
    public Optional<OffreDTO> partialUpdate(OffreDTO offreDTO) {
        LOG.debug("Request to partially update Offre : {}", offreDTO);
        return offreRepository.findById(offreDTO.getId())
                .map(existingOffre -> {
                    offreMapper.partialUpdate(existingOffre, offreDTO);
                    return existingOffre;
                })
                .map(offreRepository::save)
                .map(offreMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OffreDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Offres");
        return offreRepository.findAll(pageable).map(offreMapper::toDto);
    }

    @Override
    public Page<OffreDTO> findAllWithEagerRelationships(Pageable pageable) {
        return offreRepository.findAllWithEagerRelationships(pageable).map(offreMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OffreDTO> findOne(Long id) {
        LOG.debug("Request to get Offre : {}", id);
        return offreRepository.findOneWithEagerRelationships(id).map(offreMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Offre : {}", id);
        offreRepository.deleteById(id);
    }

    // ====================== RECHERCHE ======================

    @Override
    @Transactional(readOnly = true)
    public Page<OffreDTO> rechercheParCriterePourEntreprise(CritereRechercheOffres criteria, Long entrepriseId, Pageable pageable) {
        Specification<Offre> spec = OffreSpecification.getOffres(criteria);
        spec = spec.and((root, query, builder) -> builder.equal(root.get("entreprise").get("id"), entrepriseId));
        return offreRepository.findAll(spec, pageable).map(offreMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OffreDTO> rechercheParCriterePourCandidat(CritereRechercheOffres criteria, Pageable pageable) {
        Specification<Offre> spec = OffreSpecification.getOffres(criteria);
        Specification<Offre> nonExpireeSpec = (root, query, builder) ->
                builder.or(
                    builder.isNull(root.get("dateExpiration")),
                    builder.greaterThanOrEqualTo(root.get("dateExpiration"), LocalDate.now())
                );
        spec = spec.and(nonExpireeSpec);
        return offreRepository.findAll(spec, pageable).map(offreMapper::toDto);
    }

    // ====================== OFFRES PUBLIQUES ======================

    @Override
    @Transactional(readOnly = true)
    public Page<OffreDTO> getAllOffresNonExpirees(Pageable pageable) {
        Page<Offre> page = offreRepository.findAllNonExpired(LocalDate.now(), pageable);
        return page.map(offreMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OffreDTO> getLatestOffresNonExpirees(int size, LocalDate today) {
        Pageable pageable = PageRequest.of(0, size);
        Page<Offre> page = offreRepository.findLatestNonExpired(today, pageable);
        return page.map(offreMapper::toDto).getContent();
    }
}