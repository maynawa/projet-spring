package job.service;

import java.util.Optional;
import job.service.dto.SecteurDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link job.domain.Secteur}.
 */
public interface SecteurService {
    /**
     * Save a secteur.
     *
     * @param secteurDTO the entity to save.
     * @return the persisted entity.
     */
    SecteurDTO save(SecteurDTO secteurDTO);

    /**
     * Updates a secteur.
     *
     * @param secteurDTO the entity to update.
     * @return the persisted entity.
     */
    SecteurDTO update(SecteurDTO secteurDTO);

    /**
     * Partially updates a secteur.
     *
     * @param secteurDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SecteurDTO> partialUpdate(SecteurDTO secteurDTO);

    /**
     * Get all the secteurs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SecteurDTO> findAll(Pageable pageable);

    /**
     * Get the "id" secteur.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SecteurDTO> findOne(Long id);

    /**
     * Delete the "id" secteur.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
