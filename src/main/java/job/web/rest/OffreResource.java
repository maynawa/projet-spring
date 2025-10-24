package job.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import job.domain.Entreprise;
import job.repository.EntrepriseRepository;
import job.repository.OffreRepository;
import job.service.OffreService;
import job.service.dto.OffreDTO;
import job.service.dto.DomaineDTO;
import job.service.dto.SecteurDTO;
import job.service.mapper.DomaineMapper;
import job.service.mapper.SecteurMapper;
import job.service.critere.CritereRechercheOffres;
import job.web.rest.errors.BadRequestAlertException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

@RestController
@RequestMapping("/api/offres")
public class OffreResource {

    private static final Logger LOG = LoggerFactory.getLogger(OffreResource.class);
    private static final String ENTITY_NAME = "offre";

    @Value("${jhipster.clientApp.name}")
    @SuppressWarnings("unused")
    private String applicationName;

    private final OffreService offreService;
    private final OffreRepository offreRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final DomaineMapper domaineMapper;
    private final SecteurMapper secteurMapper;

    public OffreResource(OffreService offreService,
                         OffreRepository offreRepository,
                         EntrepriseRepository entrepriseRepository,
                         DomaineMapper domaineMapper,
                         SecteurMapper secteurMapper) {
        this.offreService = offreService;
        this.offreRepository = offreRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.domaineMapper = domaineMapper;
        this.secteurMapper = secteurMapper;
    }

    // ===================== CREATION =====================
    @PostMapping("")
    @PreAuthorize("hasRole('ENTREPRISE')")
    public ResponseEntity<OffreDTO> creerOffre(@RequestBody OffreDTO offreDTO,
                                               @AuthenticationPrincipal UserDetails user) {
        LOG.debug("REST request to create Offre : {}", offreDTO);
        OffreDTO saved = offreService.createOffre(offreDTO, user.getUsername());
        return ResponseEntity.ok(saved);
    }

    // ===================== MISE A JOUR =====================
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ENTREPRISE')")
    public ResponseEntity<OffreDTO> updateOffre(@PathVariable Long id, @Valid @RequestBody OffreDTO offreDTO) {
        LOG.debug("REST request to update Offre : {}, {}", id, offreDTO);
        if (offreDTO.getId() == null || !Objects.equals(id, offreDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!offreRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        OffreDTO updated = offreService.update(offreDTO);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping(value = "/{id}", consumes = {"application/json", "application/merge-patch+json"})
    @PreAuthorize("hasRole('ENTREPRISE')")
    public ResponseEntity<OffreDTO> partialUpdateOffre(@PathVariable Long id, @NotNull @RequestBody OffreDTO offreDTO) {
        LOG.debug("REST request to partial update Offre : {}, {}", id, offreDTO);
        if (offreDTO.getId() == null || !Objects.equals(id, offreDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!offreRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OffreDTO> result = offreService.partialUpdate(offreDTO);
        return ResponseUtil.wrapOrNotFound(result);
    }

    // ===================== LISTE OFFRES =====================
    @GetMapping("")
    public ResponseEntity<List<OffreDTO>> getAllOffres(Pageable pageable) {
        LOG.debug("REST request to get all Offres (non-expired)");
        Page<OffreDTO> page = offreService.getAllOffresNonExpirees(pageable);

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    

    // ===================== OFFRE PAR ID =====================
    @GetMapping("/{id}")
    public ResponseEntity<OffreDTO> getOffre(@PathVariable Long id) {
        LOG.debug("REST request to get Offre : {}", id);
        Optional<OffreDTO> offreDTOOpt = offreService.findOne(id);

        if (offreDTOOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        OffreDTO offreDTO = offreDTOOpt.get();

        // Ne retourner que les offres non expirées pour l'accès public
        if (offreDTO.getDateExpiration() != null && offreDTO.getDateExpiration().isBefore(LocalDate.now())) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(offreDTO);
    }

    // ===================== OFFRES RECENTES =====================
    @GetMapping("/latest")
    public ResponseEntity<List<OffreDTO>> getLatestOffres(@RequestParam(defaultValue = "6") int size) {
        LOG.debug("REST request to get latest Offres");
        List<OffreDTO> latest = offreService.getLatestOffresNonExpirees(size, LocalDate.now());
        return ResponseEntity.ok(latest);
    }

    // ===================== SUPPRESSION =====================
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ENTREPRISE')")
    public ResponseEntity<Void> deleteOffre(@PathVariable Long id) {
        LOG.debug("REST request to delete Offre : {}", id);
        offreService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== RECHERCHE =====================
    @PostMapping("/search")
    public ResponseEntity<List<OffreDTO>> searchOffres(
            @RequestBody CritereRechercheOffres criteria,
            Pageable pageable,
            @AuthenticationPrincipal UserDetails userDetails) {

        LOG.debug("REST request to search Offres with criteria : {}", criteria);
        Page<OffreDTO> page;

        boolean isEntreprise = userDetails != null && userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ENTREPRISE"));

        // Si une entreprise est connectée → on filtre parmi ses propres offres
        if (isEntreprise) {
            Entreprise entreprise = entrepriseRepository.findByEmail(userDetails.getUsername())
                    .orElseThrow(() -> new RuntimeException("Entreprise non trouvée"));
            page = offreService.rechercheParCriterePourEntreprise(criteria, entreprise.getId(), pageable);
        }
        // Sinon (candidat ou utilisateur non connecté) → recherche générale
        else {
            page = offreService.rechercheParCriterePourCandidat(criteria, pageable);
        }

        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(
                ServletUriComponentsBuilder.fromCurrentRequest(), page);

        return ResponseEntity.ok()
                .headers(headers)
                .body(page.getContent());
    }

    // Remplacer ces deux méthodes dans OffreResource

}