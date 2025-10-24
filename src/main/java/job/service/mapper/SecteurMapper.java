package job.service.mapper;

import job.domain.Secteur;
import job.service.dto.SecteurDTO;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface SecteurMapper {

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    SecteurDTO toDto(Secteur secteur);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nom", source = "nom")
    Secteur toEntity(SecteurDTO dto);
    @Mapping(target = "nom", source = "nom")
    void partialUpdate(@MappingTarget Secteur entity, SecteurDTO dto);
}
