package job.service.impl;

import java.util.Optional;
import job.domain.PosterCv;
import job.repository.PosterCvRepository;
import job.service.PosterCvService;
import job.service.dto.PosterCvDTO;
import job.service.mapper.PosterCvMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link job.domain.PosterCv}.
 */
@Service
@Transactional
public class PosterCvServiceImpl implements PosterCvService {

    private static final Logger LOG = LoggerFactory.getLogger(PosterCvServiceImpl.class);

    private final PosterCvRepository posterCvRepository;

    private final PosterCvMapper posterCvMapper;

    public PosterCvServiceImpl(PosterCvRepository posterCvRepository, PosterCvMapper posterCvMapper) {
        this.posterCvRepository = posterCvRepository;
        this.posterCvMapper = posterCvMapper;
    }

    @Override
    public PosterCvDTO save(PosterCvDTO posterCvDTO) {
        LOG.debug("Request to save PosterCv : {}", posterCvDTO);
        PosterCv posterCv = posterCvMapper.toEntity(posterCvDTO);
        posterCv = posterCvRepository.save(posterCv);
        return posterCvMapper.toDto(posterCv);
    }

    @Override
    public PosterCvDTO update(PosterCvDTO posterCvDTO) {
        LOG.debug("Request to update PosterCv : {}", posterCvDTO);
        PosterCv posterCv = posterCvMapper.toEntity(posterCvDTO);
        posterCv = posterCvRepository.save(posterCv);
        return posterCvMapper.toDto(posterCv);
    }

    @Override
    public Optional<PosterCvDTO> partialUpdate(PosterCvDTO posterCvDTO) {
        LOG.debug("Request to partially update PosterCv : {}", posterCvDTO);

        return posterCvRepository
            .findById(posterCvDTO.getId())
            .map(existingPosterCv -> {
                posterCvMapper.partialUpdate(existingPosterCv, posterCvDTO);

                return existingPosterCv;
            })
            .map(posterCvRepository::save)
            .map(posterCvMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PosterCvDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all PosterCvs");
        return posterCvRepository.findAll(pageable).map(posterCvMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PosterCvDTO> findOne(Long id) {
        LOG.debug("Request to get PosterCv : {}", id);
        return posterCvRepository.findById(id).map(posterCvMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PosterCv : {}", id);
        posterCvRepository.deleteById(id);
    }
}
