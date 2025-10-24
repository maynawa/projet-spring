package job.repository;

import java.util.List;
import java.util.Optional;
import job.domain.Entreprise;
import org.springframework.data.domain.Page;

public interface EntrepriseRepositoryWithBagRelationships {
    Optional<Entreprise> fetchBagRelationships(Optional<Entreprise> entreprise);

    List<Entreprise> fetchBagRelationships(List<Entreprise> entreprises);

    Page<Entreprise> fetchBagRelationships(Page<Entreprise> entreprises);
}
