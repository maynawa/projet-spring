package job.service;

import java.util.Optional;
import job.service.dto.PosterCvDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link job.domain.PosterCv}.
 */
public interface PosterCvService {
    /**
     * Save a posterCv.
     *
     * @param posterCvDTO the entity to save.
     * @return the persisted entity.
     */
    PosterCvDTO save(PosterCvDTO posterCvDTO);

    /**
     * Updates a posterCv.
     *
     * @param posterCvDTO the entity to update.
     * @return the persisted entity.
     */
    PosterCvDTO update(PosterCvDTO posterCvDTO);

    /**
     * Partially updates a posterCv.
     *
     * @param posterCvDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PosterCvDTO> partialUpdate(PosterCvDTO posterCvDTO);

    /**
     * Get all the posterCvs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<PosterCvDTO> findAll(Pageable pageable);

    /**
     * Get the "id" posterCv.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PosterCvDTO> findOne(Long id);
    

    /**
     * Delete the "id" posterCv.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
