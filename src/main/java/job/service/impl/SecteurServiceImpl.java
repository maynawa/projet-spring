package job.service.impl;

import java.util.Optional;
import job.domain.Secteur;
import job.repository.SecteurRepository;
import job.service.SecteurService;
import job.service.dto.SecteurDTO;
import job.service.mapper.SecteurMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link job.domain.Secteur}.
 */
@Service
@Transactional
public class SecteurServiceImpl implements SecteurService {

    private static final Logger LOG = LoggerFactory.getLogger(SecteurServiceImpl.class);

    private final SecteurRepository secteurRepository;

    private final SecteurMapper secteurMapper;

    public SecteurServiceImpl(SecteurRepository secteurRepository, SecteurMapper secteurMapper) {
        this.secteurRepository = secteurRepository;
        this.secteurMapper = secteurMapper;
    }

    @Override
    public SecteurDTO save(SecteurDTO secteurDTO) {
        LOG.debug("Request to save Secteur : {}", secteurDTO);
        Secteur secteur = secteurMapper.toEntity(secteurDTO);
        secteur = secteurRepository.save(secteur);
        return secteurMapper.toDto(secteur);
    }

    @Override
    public SecteurDTO update(SecteurDTO secteurDTO) {
        LOG.debug("Request to update Secteur : {}", secteurDTO);
        Secteur secteur = secteurMapper.toEntity(secteurDTO);
        secteur = secteurRepository.save(secteur);
        return secteurMapper.toDto(secteur);
    }

    @Override
    public Optional<SecteurDTO> partialUpdate(SecteurDTO secteurDTO) {
        LOG.debug("Request to partially update Secteur : {}", secteurDTO);

        return secteurRepository
            .findById(secteurDTO.getId())
            .map(existingSecteur -> {
                secteurMapper.partialUpdate(existingSecteur, secteurDTO);

                return existingSecteur;
            })
            .map(secteurRepository::save)
            .map(secteurMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SecteurDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Secteurs");
        return secteurRepository.findAll(pageable).map(secteurMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SecteurDTO> findOne(Long id) {
        LOG.debug("Request to get Secteur : {}", id);
        return secteurRepository.findById(id).map(secteurMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Secteur : {}", id);
        secteurRepository.deleteById(id);
    }
}
