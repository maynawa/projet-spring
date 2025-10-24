package job.service.mapper;

import static job.domain.SecteurAsserts.*;
import static job.domain.SecteurTestSamples.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecteurMapperTest {

    @Autowired
    private SecteurMapper secteurMapper;

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getSecteurSample1();
        var actual = secteurMapper.toEntity(secteurMapper.toDto(expected));
        assertSecteurAllPropertiesEquals(expected, actual);
    }
}
