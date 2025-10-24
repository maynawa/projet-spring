package job.service.mapper;

import job.domain.Candidat;
import job.service.dto.CandidatDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Candidat} and its DTO {@link CandidatDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CandidatMapper extends EntityMapper<CandidatDTO, Candidat> {}
