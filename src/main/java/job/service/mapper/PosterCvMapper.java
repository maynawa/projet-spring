package job.service.mapper;

import job.domain.Candidat;
import job.domain.Domaine;
import job.domain.PosterCv;
import job.service.dto.CandidatDTO;
import job.service.dto.DomaineDTO;
import job.service.dto.PosterCvDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PosterCv} and its DTO {@link PosterCvDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PosterCvMapper extends EntityMapper<PosterCvDTO, PosterCv> {
    @Mapping(target = "domaine", source = "domaine", qualifiedByName = "domaineId")
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    @Override
    PosterCvDTO toDto(PosterCv s);

    @Named("domaineId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DomaineDTO toDtoDomaineId(Domaine domaine);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);
}
