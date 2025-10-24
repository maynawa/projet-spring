package job.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import job.domain.Entreprise;

/**
 * Spring Data JPA repository for the Entreprise entity.
 *
 * When extending this class, extend EntrepriseRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface EntrepriseRepository extends EntrepriseRepositoryWithBagRelationships, JpaRepository<Entreprise, Long> {

    Optional<Entreprise> findByEmail(String email);

    default Optional<Entreprise> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findById(id));

    }





}
