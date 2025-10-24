package job.web.rest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import job.repository.PosterCvRepository;
import job.service.PosterCvService;
import job.service.dto.PosterCvDTO;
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
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ContentDisposition;
import org.springframework.http.ResponseEntity;
import job.service.PosterCvService;
import job.service.dto.PosterCvDTO;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ContentDisposition;




/**
 * REST controller for managing {@link job.domain.PosterCv}.
 */
@RestController
@RequestMapping("/api/poster-cvs")
public class PosterCvResource {

    private static final Logger LOG = LoggerFactory.getLogger(PosterCvResource.class);

    private static final String ENTITY_NAME = "posterCv";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PosterCvService posterCvService;

    private final PosterCvRepository posterCvRepository;

    public PosterCvResource(PosterCvService posterCvService, PosterCvRepository posterCvRepository) {
        this.posterCvService = posterCvService;
        this.posterCvRepository = posterCvRepository;
    }

    /**
     * {@code POST  /poster-cvs} : Create a new posterCv.
     *
     * @param posterCvDTO the posterCvDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new posterCvDTO, or with status {@code 400 (Bad Request)} if the posterCv has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<PosterCvDTO> createPosterCv(@Valid @RequestBody PosterCvDTO posterCvDTO) throws URISyntaxException {
        LOG.debug("REST request to save PosterCv : {}", posterCvDTO);
        if (posterCvDTO.getId() != null) {
            throw new BadRequestAlertException("A new posterCv cannot already have an ID", ENTITY_NAME, "idexists");
        }
        posterCvDTO = posterCvService.save(posterCvDTO);
        return ResponseEntity.created(new URI("/api/poster-cvs/" + posterCvDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, posterCvDTO.getId().toString()))
            .body(posterCvDTO);
    }

    /**
     * {@code PUT  /poster-cvs/:id} : Updates an existing posterCv.
     *
     * @param id the id of the posterCvDTO to save.
     * @param posterCvDTO the posterCvDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated posterCvDTO,
     * or with status {@code 400 (Bad Request)} if the posterCvDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the posterCvDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<PosterCvDTO> updatePosterCv(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PosterCvDTO posterCvDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update PosterCv : {}, {}", id, posterCvDTO);
        if (posterCvDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, posterCvDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!posterCvRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        posterCvDTO = posterCvService.update(posterCvDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, posterCvDTO.getId().toString()))
            .body(posterCvDTO);
    }

    /**
     * {@code PATCH  /poster-cvs/:id} : Partial updates given fields of an existing posterCv, field will ignore if it is null
     *
     * @param id the id of the posterCvDTO to save.
     * @param posterCvDTO the posterCvDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated posterCvDTO,
     * or with status {@code 400 (Bad Request)} if the posterCvDTO is not valid,
     * or with status {@code 404 (Not Found)} if the posterCvDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the posterCvDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PosterCvDTO> partialUpdatePosterCv(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PosterCvDTO posterCvDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PosterCv partially : {}, {}", id, posterCvDTO);
        if (posterCvDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, posterCvDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!posterCvRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<PosterCvDTO> result = posterCvService.partialUpdate(posterCvDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, posterCvDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /poster-cvs} : get all the posterCvs.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of posterCvs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<PosterCvDTO>> getAllPosterCvs(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of PosterCvs");
        Page<PosterCvDTO> page = posterCvService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadCv(@PathVariable Long id) throws IOException {
        Optional<PosterCvDTO> posterCvOpt = posterCvService.findOne(id);
        if (posterCvOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        PosterCvDTO posterCvDTO = posterCvOpt.get();
        String fileName = posterCvDTO.getCv(); // nom du fichier stocké
        Path filePath = Paths.get("chemin/vers/cv/" + fileName);

        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(filePath.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF) // ou détecter dynamiquement
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(resource);
    }




    /**
     * {@code GET  /poster-cvs/:id} : get the "id" posterCv.
     *
     * @param id the id of the posterCvDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the posterCvDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PosterCvDTO> getPosterCv(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PosterCv : {}", id);
        Optional<PosterCvDTO> posterCvDTO = posterCvService.findOne(id);
        return ResponseUtil.wrapOrNotFound(posterCvDTO);
    }

    /**
     * {@code DELETE  /poster-cvs/:id} : delete the "id" posterCv.
     *
     * @param id the id of the posterCvDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePosterCv(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PosterCv : {}", id);
        posterCvService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
