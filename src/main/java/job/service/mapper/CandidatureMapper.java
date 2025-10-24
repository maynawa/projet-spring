package job.service.mapper;

import job.domain.Candidat;
import job.domain.Candidature;
import job.domain.Entreprise;
import job.domain.Offre;
import job.service.dto.CandidatDTO;
import job.service.dto.CandidatureDTO;
import job.service.dto.EntrepriseDTO;
import job.service.dto.OffreDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Candidature} and its DTO {@link CandidatureDTO}.
 */
@Mapper(componentModel = "spring")
public interface CandidatureMapper extends EntityMapper<CandidatureDTO, Candidature> {
    @Mapping(target = "offre", source = "offre", qualifiedByName = "offreId")
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    @Mapping(target = "entreprise", source = "entreprise", qualifiedByName = "entrepriseId")
    CandidatureDTO toDto(Candidature s);

    @Named("offreId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OffreDTO toDtoOffreId(Offre offre);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);

    @Named("entrepriseId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EntrepriseDTO toDtoEntrepriseId(Entreprise entreprise);
}
