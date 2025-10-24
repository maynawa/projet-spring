package job.service.mapper;

import static job.domain.PosterCvAsserts.*;
import static job.domain.PosterCvTestSamples.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PosterCvMapperTest {

    @Autowired
    private PosterCvMapper posterCvMapper;

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPosterCvSample1();
        var actual = posterCvMapper.toEntity(posterCvMapper.toDto(expected));
        assertPosterCvAllPropertiesEquals(expected, actual);
    }
}
