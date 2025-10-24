package job.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import job.repository.SecteurRepository;
import job.service.SecteurService;
import job.service.dto.SecteurDTO;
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
 * REST controller for managing {@link job.domain.Secteur}.
 */
@RestController
@RequestMapping("/api/secteurs")
public class SecteurResource {

    private static final Logger LOG = LoggerFactory.getLogger(SecteurResource.class);

    private static final String ENTITY_NAME = "secteur";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SecteurService secteurService;

    private final SecteurRepository secteurRepository;

    public SecteurResource(SecteurService secteurService, SecteurRepository secteurRepository) {
        this.secteurService = secteurService;
        this.secteurRepository = secteurRepository;
    }

    /**
     * {@code POST  /secteurs} : Create a new secteur.
     *
     * @param secteurDTO the secteurDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new secteurDTO, or with status {@code 400 (Bad Request)} if the secteur has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<SecteurDTO> createSecteur(@Valid @RequestBody SecteurDTO secteurDTO) throws URISyntaxException {
        LOG.debug("REST request to save Secteur : {}", secteurDTO);
        if (secteurDTO.getId() != null) {
            throw new BadRequestAlertException("A new secteur cannot already have an ID", ENTITY_NAME, "idexists");
        }
        secteurDTO = secteurService.save(secteurDTO);
        return ResponseEntity.created(new URI("/api/secteurs/" + secteurDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, secteurDTO.getId().toString()))
            .body(secteurDTO);
    }

    /**
     * {@code PUT  /secteurs/:id} : Updates an existing secteur.
     *
     * @param id the id of the secteurDTO to save.
     * @param secteurDTO the secteurDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated secteurDTO,
     * or with status {@code 400 (Bad Request)} if the secteurDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the secteurDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<SecteurDTO> updateSecteur(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SecteurDTO secteurDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Secteur : {}, {}", id, secteurDTO);
        if (secteurDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, secteurDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!secteurRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        secteurDTO = secteurService.update(secteurDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, secteurDTO.getId().toString()))
            .body(secteurDTO);
    }

    /**
     * {@code PATCH  /secteurs/:id} : Partial updates given fields of an existing secteur, field will ignore if it is null
     *
     * @param id the id of the secteurDTO to save.
     * @param secteurDTO the secteurDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated secteurDTO,
     * or with status {@code 400 (Bad Request)} if the secteurDTO is not valid,
     * or with status {@code 404 (Not Found)} if the secteurDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the secteurDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SecteurDTO> partialUpdateSecteur(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SecteurDTO secteurDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Secteur partially : {}, {}", id, secteurDTO);
        if (secteurDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, secteurDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!secteurRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SecteurDTO> result = secteurService.partialUpdate(secteurDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, secteurDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /secteurs} : get all the secteurs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of secteurs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<SecteurDTO>> getAllSecteurs(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Secteurs");
        Page<SecteurDTO> page = secteurService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /secteurs/:id} : get the "id" secteur.
     *
     * @param id the id of the secteurDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the secteurDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SecteurDTO> getSecteur(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Secteur : {}", id);
        Optional<SecteurDTO> secteurDTO = secteurService.findOne(id);
        return ResponseUtil.wrapOrNotFound(secteurDTO);
    }

    /**
     * {@code DELETE  /secteurs/:id} : delete the "id" secteur.
     *
     * @param id the id of the secteurDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSecteur(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Secteur : {}", id);
        secteurService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
