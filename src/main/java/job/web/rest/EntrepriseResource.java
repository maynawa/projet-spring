package job.web.rest;

import job.service.EntrepriseService;
import job.service.OffreService;
import job.service.dto.EntrepriseDTO;
import job.service.dto.OffreDTO;
import job.repository.EntrepriseRepository;
import job.service.critere.CritereRechercheOffres;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/entreprises")
public class EntrepriseResource {

    private final Logger log = LoggerFactory.getLogger(EntrepriseResource.class);
    private final EntrepriseService entrepriseService;
    private final OffreService offreService;

    public EntrepriseResource(EntrepriseService entrepriseService, OffreService offreService) {
        this.entrepriseService = entrepriseService;
        this.offreService = offreService;
    }

    /**
     * POST  /entreprises : Create a new entreprise.
     */
    @PostMapping
    public ResponseEntity<EntrepriseDTO> createEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) throws URISyntaxException {
        log.debug("REST request to save Entreprise : {}", entrepriseDTO);
        EntrepriseDTO result = entrepriseService.save(entrepriseDTO);
        return ResponseEntity
                .created(new URI("/api/entreprises/" + result.getId()))
                .body(result);
    }

    /**
     * PUT  /entreprises : Update an existing entreprise.
     */
    @PutMapping
    public ResponseEntity<EntrepriseDTO> updateEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        log.debug("REST request to update Entreprise : {}", entrepriseDTO);
        EntrepriseDTO result = entrepriseService.update(entrepriseDTO);
        return ResponseEntity.ok(result);
    }

    /**
     * PATCH  /entreprises : Partial update of an entreprise.
     */
    @PatchMapping
    public ResponseEntity<EntrepriseDTO> partialUpdateEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        log.debug("REST request to partially update Entreprise : {}", entrepriseDTO);
        Optional<EntrepriseDTO> result = entrepriseService.partialUpdate(entrepriseDTO);
        return result.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET  /entreprises : get all entreprises with pagination.
     */
    @GetMapping
    public ResponseEntity<Page<EntrepriseDTO>> getAllEntreprises(Pageable pageable) {
        log.debug("REST request to get a page of Entreprises");
        Page<EntrepriseDTO> page = entrepriseService.findAll(pageable);
        return ResponseEntity.ok(page);
    }

    /**
     * GET  /entreprises/{id} : get the "id" entreprise.
     */
    @GetMapping("/{id}")
    public ResponseEntity<EntrepriseDTO> getEntreprise(@PathVariable Long id) {
        log.debug("REST request to get Entreprise : {}", id);
        Optional<EntrepriseDTO> entrepriseDTO = entrepriseService.findOne(id);
        return entrepriseDTO.map(ResponseEntity::ok)
                             .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE  /entreprises/{id} : delete the "id" entreprise.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntreprise(@PathVariable Long id) {
        log.debug("REST request to delete Entreprise : {}", id);
        entrepriseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/offres-en-cours")
    public ResponseEntity<Page<OffreDTO>> getOffresEnCours(@PathVariable Long id, Pageable pageable) {
        log.debug("REST request to get current offers for Entreprise : {}", id);
        Page<OffreDTO> offres = entrepriseService.getOffresEnCours(id, pageable);
        return ResponseEntity.ok(offres);
    }

    @GetMapping("/{id}/offres-expirees")
    public ResponseEntity<Page<OffreDTO>> getHistoriqueOffres(@PathVariable Long id, Pageable pageable) {
        log.debug("REST request to get expired offers for Entreprise : {}", id);
        Page<OffreDTO> offresExpirees = entrepriseService.getHistoriqueOffres(id, pageable);
        return ResponseEntity.ok(offresExpirees);
    }
    @GetMapping("/{id}/recherche")
    public ResponseEntity<Page<OffreDTO>> recherchePourEntreprise(
            CritereRechercheOffres criteria,
            @PathVariable Long entrepriseId,
            Pageable pageable) {

        Page<OffreDTO> page = offreService.rechercheParCriterePourEntreprise(criteria, entrepriseId, pageable);
        return ResponseEntity.ok(page);
    }

}
