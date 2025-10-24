package job.service.mapper;

import java.util.Set;
import java.util.stream.Collectors;
import job.domain.Domaine;
import job.domain.Entreprise;
import job.domain.Offre;
import job.domain.Secteur;
import job.service.dto.DomaineDTO;
import job.service.dto.EntrepriseDTO;
import job.service.dto.OffreDTO;
import job.service.dto.SecteurDTO;
import org.mapstruct.*;



/**
 * Mapper pour l'entité {@link Offre} et son DTO {@link OffreDTO}.
 */
@Mapper(componentModel = "spring")
public interface OffreMapper extends EntityMapper<OffreDTO, Offre> {

    @Mapping(target = "entreprise", source = "entreprise", qualifiedByName = "toEntrepriseDTO")
    @Mapping(target = "domaines", source = "domaines", qualifiedByName = "domaineIdSet")
    @Mapping(target = "secteurs", source = "secteurs", qualifiedByName = "secteurIdSet")
    @Mapping(source = "entreprise.email", target = "entrepriseEmail")
    @Mapping(target = "nomsDomaines", source = "domaines", qualifiedByName = "toNomsDomaines")
    @Mapping(target = "nomsSecteurs", source = "secteurs", qualifiedByName = "toNomsSecteurs")
    @Override
    OffreDTO toDto(Offre offre);

    // Mapping entreprise complet
    @Named("toEntrepriseDTO")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "region", source = "region")
    @Mapping(target = "adresse", source = "adresse")
    EntrepriseDTO toEntrepriseDTO(Entreprise entreprise);

    // Domaines et Secteurs
    @Named("domaineId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    DomaineDTO toDtoDomaineId(Domaine domaine);

    @Named("domaineIdSet")
    default Set<DomaineDTO> toDtoDomaineIdSet(Set<Domaine> domaines) {
        return domaines.stream().map(this::toDtoDomaineId).collect(Collectors.toSet());
    }

    @Named("secteurId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    SecteurDTO toDtoSecteurId(Secteur secteur);

    @Named("secteurIdSet")
    default Set<SecteurDTO> toDtoSecteurIdSet(Set<Secteur> secteurs) {
        return secteurs.stream().map(this::toDtoSecteurId).collect(Collectors.toSet());
    }

    // ➕ Ajout de deux méthodes personnalisées
    @Named("toNomsDomaines")
    default Set<String> toNomsDomaines(Set<Domaine> domaines) {
        return domaines == null ? Set.of() : domaines.stream().map(Domaine::getNom).collect(Collectors.toSet());
    }

    @Named("toNomsSecteurs")
    default Set<String> toNomsSecteurs(Set<Secteur> secteurs) {
        return secteurs == null ? Set.of() : secteurs.stream().map(Secteur::getNom).collect(Collectors.toSet());
    }
}
