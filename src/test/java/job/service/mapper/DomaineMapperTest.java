package job.service.mapper;

import static job.domain.DomaineAsserts.*;
import static job.domain.DomaineTestSamples.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DomaineMapperTest {

    @Autowired
    private DomaineMapper domaineMapper;

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDomaineSample1();
        var actual = domaineMapper.toEntity(domaineMapper.toDto(expected));
        assertDomaineAllPropertiesEquals(expected, actual);
    }
}
