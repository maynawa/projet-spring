package job.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import job.domain.Entreprise;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

/**
 * Utility repository to load bag relationships based on https://vladmihalcea.com/hibernate-multiplebagfetchexception/
 */
public class EntrepriseRepositoryWithBagRelationshipsImpl implements EntrepriseRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String ENTREPRISES_PARAMETER = "entreprises";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Entreprise> fetchBagRelationships(Optional<Entreprise> entreprise) {
        return entreprise.map(this::fetchDomaines).map(this::fetchSecteurs);
    }

    @Override
    public Page<Entreprise> fetchBagRelationships(Page<Entreprise> entreprises) {
        return new PageImpl<>(fetchBagRelationships(entreprises.getContent()), entreprises.getPageable(), entreprises.getTotalElements());
    }

    @Override
    public List<Entreprise> fetchBagRelationships(List<Entreprise> entreprises) {
        return Optional.of(entreprises).map(this::fetchDomaines).map(this::fetchSecteurs).orElse(Collections.emptyList());
    }

    Entreprise fetchDomaines(Entreprise result) {
        return entityManager
            .createQuery(
                "select entreprise from Entreprise entreprise left join fetch entreprise.domaines where entreprise.id = :id",
                Entreprise.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<Entreprise> fetchDomaines(List<Entreprise> entreprises) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, entreprises.size()).forEach(index -> order.put(entreprises.get(index).getId(), index));
        List<Entreprise> result = entityManager
            .createQuery(
                "select entreprise from Entreprise entreprise left join fetch entreprise.domaines where entreprise in :entreprises",
                Entreprise.class
            )
            .setParameter(ENTREPRISES_PARAMETER, entreprises)
            .getResultList();
        Collections.sort(result, (o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }

    Entreprise fetchSecteurs(Entreprise result) {
        return entityManager
            .createQuery(
                "select entreprise from Entreprise entreprise left join fetch entreprise.secteurs where entreprise.id = :id",
                Entreprise.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<Entreprise> fetchSecteurs(List<Entreprise> entreprises) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, entreprises.size()).forEach(index -> order.put(entreprises.get(index).getId(), index));
        List<Entreprise> result = entityManager
            .createQuery(
                "select entreprise from Entreprise entreprise left join fetch entreprise.secteurs where entreprise in :entreprises",
                Entreprise.class
            )
            .setParameter(ENTREPRISES_PARAMETER, entreprises)
            .getResultList();
        Collections.sort(result, (o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
