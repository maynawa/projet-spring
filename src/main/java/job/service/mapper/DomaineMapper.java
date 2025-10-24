package job.service.mapper;

import job.domain.Domaine;
import job.service.dto.DomaineDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DomaineMapper {

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    DomaineDTO toDto(Domaine domaine);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    Domaine toEntity(DomaineDTO dto);
    @Mapping(target = "nom", source = "nom")
    void partialUpdate(@MappingTarget Domaine entity, DomaineDTO dto);
}
