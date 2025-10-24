package job.service.mapper;

import java.util.Set;
import java.util.stream.Collectors;
import job.domain.Domaine;
import job.domain.Entreprise;
import job.domain.Secteur;
import job.service.dto.DomaineDTO;
import job.service.dto.EntrepriseDTO;
import job.service.dto.SecteurDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

/**
 * Mapper for the entity {@link Entreprise} and its DTO {@link EntrepriseDTO}.
 */
@Mapper(componentModel = "spring")
public interface EntrepriseMapper extends EntityMapper<EntrepriseDTO, Entreprise> {

    // Mapping DTO complet (domaines et secteurs limités à id et nom)
    @Mapping(target = "domaines", source = "domaines", qualifiedByName = "domaineIdSet")
    @Mapping(target = "secteurs", source = "secteurs", qualifiedByName = "secteurIdSet")
    EntrepriseDTO toDto(Entreprise entreprise);

    // Mapping Entity complet
    @Mapping(target = "domaines", ignore = true)
    @Mapping(target = "secteurs", ignore = true)
    Entreprise toEntity(EntrepriseDTO dto);

    // Mapping partiel pour update
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "nom", source = "nom")
    void partialUpdate(@MappingTarget Entreprise entity, EntrepriseDTO dto);

    // ---- Domaines ----
    @Named("domaineId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    DomaineDTO toDtoDomaineId(Domaine domaine);

    @Named("domaineIdSet")
    default Set<DomaineDTO> toDtoDomaineIdSet(Set<Domaine> domaines) {
        return domaines.stream().map(this::toDtoDomaineId).collect(Collectors.toSet());
    }

    // ---- Secteurs ----
    @Named("secteurId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    SecteurDTO toDtoSecteurId(Secteur secteur);

    @Named("secteurIdSet")
    default Set<SecteurDTO> toDtoSecteurIdSet(Set<Secteur> secteurs) {
        return secteurs.stream().map(this::toDtoSecteurId).collect(Collectors.toSet());
    }
}
