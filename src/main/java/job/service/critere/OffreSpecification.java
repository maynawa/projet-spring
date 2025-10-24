package job.service.critere;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import job.domain.Offre;

public class OffreSpecification {

    public static Specification<Offre> getOffres(CritereRechercheOffres criteria) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            boolean hasFilter = false; // Vérifie si au moins un critère est fourni

            // ============================
            // Recherche par mot-clé multiple (séparés par "/")
            // ============================
            if (criteria.getMotCle() != null && !criteria.getMotCle().isBlank()) {
                hasFilter = true;
                String[] mots = criteria.getMotCle().toLowerCase().split("/");
                List<Predicate> motsEtPredicates = new ArrayList<>();

                for (String mot : mots) {
                    String pattern = "%" + mot.trim() + "%";
                    List<Predicate> motPredicates = new ArrayList<>();

                    // Titre
                    motPredicates.add(cb.like(cb.lower(root.get("titre")), pattern));

                    // Domaine
                    Join<Object, Object> domaineJoin = root.join("domaines", JoinType.LEFT);
                    motPredicates.add(cb.like(cb.lower(domaineJoin.get("nom")), pattern));

                    // Secteur
                    Join<Object, Object> secteurJoin = root.join("secteurs", JoinType.LEFT);
                    motPredicates.add(cb.like(cb.lower(secteurJoin.get("nom")), pattern));

                    // Région de l'entreprise
                    Join<Object, Object> entrepriseJoin = root.join("entreprise", JoinType.LEFT);
                    motPredicates.add(cb.like(cb.lower(entrepriseJoin.get("region")), pattern));

                    // Type de contrat (CDI, CDD, STAGE)
                    motPredicates.add(cb.like(cb.lower(root.get("contrat").as(String.class)), pattern));

                    // Niveau d'étude
                    motPredicates.add(cb.like(cb.lower(root.get("niveauEtude").as(String.class)), pattern));

                    // OR interne pour chaque mot (un mot peut être dans n'importe quel champ)
                    motsEtPredicates.add(cb.or(motPredicates.toArray(new Predicate[0])));
                }

                // AND global entre les mots (tous les mots doivent être trouvés)
                predicates.add(cb.and(motsEtPredicates.toArray(new Predicate[0])));
            }

            // ============================
            // Recherche filtrée par critères explicites
            // ============================

            if (criteria.getDomaines() != null && !criteria.getDomaines().isEmpty()) {
                hasFilter = true;
                Join<Object, Object> domaineJoin = root.join("domaines", JoinType.INNER);
                predicates.add(domaineJoin.get("nom").in(criteria.getDomaines()));
            }

            if (criteria.getSecteurs() != null && !criteria.getSecteurs().isEmpty()) {
                hasFilter = true;
                Join<Object, Object> secteurJoin = root.join("secteurs", JoinType.INNER);
                predicates.add(secteurJoin.get("nom").in(criteria.getSecteurs()));
            }

            // NiveauEtude est probablement un enum, donc on vérifie uniquement null
            if (criteria.getNiveauEtude() != null) {
                hasFilter = true;
                predicates.add(cb.equal(root.get("niveauEtude"), criteria.getNiveauEtude()));
            }

            // TypeContrat est probablement un enum, donc on vérifie uniquement null
            if (criteria.getTypeContrat() != null) {
                hasFilter = true;
                predicates.add(cb.equal(root.get("contrat"), criteria.getTypeContrat()));
            }

            if (criteria.getRegion() != null && !criteria.getRegion().isBlank()) {
                hasFilter = true;
                Join<Object, Object> entrepriseJoin = root.join("entreprise", JoinType.INNER);
                predicates.add(cb.equal(cb.lower(entrepriseJoin.get("region")), criteria.getRegion().toLowerCase().trim()));
            }

            // ============================
            // Si aucun critère n'est fourni → ne rien afficher
            // ============================
            if (!hasFilter) {
                return cb.disjunction(); // Toujours faux, aucun résultat
            }

            query.distinct(true);
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
