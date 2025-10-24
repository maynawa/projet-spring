package job.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import job.repository.CandidatureRepository;
import job.service.CandidatureService;
import job.service.dto.CandidatureDTO;
import job.web.rest.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link job.domain.Candidature}.
 */
@RestController
@RequestMapping("/api/candidatures")
public class CandidatureResource {

    private static final Logger LOG = LoggerFactory.getLogger(CandidatureResource.class);
    private static final String ENTITY_NAME = "candidature";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CandidatureService candidatureService;
    private final CandidatureRepository candidatureRepository;

    public CandidatureResource(CandidatureService candidatureService, CandidatureRepository candidatureRepository) {
        this.candidatureService = candidatureService;
        this.candidatureRepository = candidatureRepository;
    }

    // ===== ENDPOINTS CRUD STANDARDS =====

    @PostMapping("")
    public ResponseEntity<CandidatureDTO> createCandidature(@Valid @RequestBody CandidatureDTO candidatureDTO) throws URISyntaxException {
        LOG.debug("REST request to save Candidature : {}", candidatureDTO);
        if (candidatureDTO.getId() != null) {
            throw new BadRequestAlertException("A new candidature cannot already have an ID", ENTITY_NAME, "idexists");
        }
        candidatureDTO = candidatureService.save(candidatureDTO);
        return ResponseEntity.created(new URI("/api/candidatures/" + candidatureDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, candidatureDTO.getId().toString()))
            .body(candidatureDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CandidatureDTO> updateCandidature(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CandidatureDTO candidatureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Candidature : {}, {}", id, candidatureDTO);
        if (candidatureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, candidatureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!candidatureRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        candidatureDTO = candidatureService.update(candidatureDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, candidatureDTO.getId().toString()))
            .body(candidatureDTO);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CandidatureDTO> partialUpdateCandidature(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CandidatureDTO candidatureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Candidature partially : {}, {}", id, candidatureDTO);
        if (candidatureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, candidatureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!candidatureRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CandidatureDTO> result = candidatureService.partialUpdate(candidatureDTO);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, candidatureDTO.getId().toString())
        );
    }

    @GetMapping("")
    public ResponseEntity<List<CandidatureDTO>> getAllCandidatures(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Candidatures");
        Page<CandidatureDTO> page = candidatureService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidatureDTO> getCandidature(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Candidature : {}", id);
        Optional<CandidatureDTO> candidatureDTO = candidatureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(candidatureDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidature(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Candidature : {}", id);
        candidatureService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    // ===== ENDPOINTS MÉTIER PERSONNALISÉS =====

    /**
     * POST /api/candidatures/postuler : Un candidat postule à une offre
     */
    @PostMapping("/postuler")
    public ResponseEntity<CandidatureDTO> postuler(
        @RequestParam("candidatId") Long candidatId,
        @RequestParam("offreId") Long offreId,
        @RequestParam("cv") String cv,
        @RequestParam(value = "lettreMotivation", required = false) String lettreMotivation
    ) throws URISyntaxException {
        LOG.debug("REST request to postuler - Candidat: {}, Offre: {}", candidatId, offreId);

        try {
            CandidatureDTO candidatureDTO = candidatureService.postuler(candidatId, offreId, cv, lettreMotivation);
            return ResponseEntity.created(new URI("/api/candidatures/" + candidatureDTO.getId()))
                .headers(HeaderUtil.createAlert(applicationName, "Candidature créée avec succès", candidatureDTO.getId().toString()))
                .body(candidatureDTO);
        } catch (IllegalStateException e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "candidatureexists");
        } catch (IllegalArgumentException e) {
            throw new BadRequestAlertException(e.getMessage(), ENTITY_NAME, "entitynotfound");
        }
    }

    /**
     * GET /api/candidatures/offre/{offreId} : Obtenir les candidatures pour une offre (pour l'entreprise)
     */
    @GetMapping("/offre/{offreId}")
    public ResponseEntity<List<CandidatureDTO>> getCandidaturesByOffre(@PathVariable("offreId") Long offreId) {
        LOG.debug("REST request to get Candidatures for offre : {}", offreId);
        List<CandidatureDTO> candidatures = candidatureService.getCandidaturesByOffre(offreId);
        return ResponseEntity.ok().body(candidatures);
    }

    /**
     * GET /api/candidatures/candidat/{candidatId} : Obtenir les candidatures d'un candidat
     */
    @GetMapping("/candidat/{candidatId}")
    public ResponseEntity<List<CandidatureDTO>> getCandidaturesByCandidat(@PathVariable("candidatId") Long candidatId) {
        LOG.debug("REST request to get Candidatures for candidat : {}", candidatId);
        List<CandidatureDTO> candidatures = candidatureService.getCandidaturesByCandidat(candidatId);
        return ResponseEntity.ok().body(candidatures);
    }
}
