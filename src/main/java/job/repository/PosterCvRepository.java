package job.repository;

import job.domain.PosterCv;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PosterCv entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PosterCvRepository extends JpaRepository<PosterCv, Long> {}
