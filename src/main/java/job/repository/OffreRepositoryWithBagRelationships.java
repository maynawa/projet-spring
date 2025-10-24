package job.repository;

import java.util.List;
import java.util.Optional;
import job.domain.Offre;
import org.springframework.data.domain.Page;

public interface OffreRepositoryWithBagRelationships {
    Optional<Offre> fetchBagRelationships(Optional<Offre> offre);

    List<Offre> fetchBagRelationships(List<Offre> offres);

    Page<Offre> fetchBagRelationships(Page<Offre> offres);
}
