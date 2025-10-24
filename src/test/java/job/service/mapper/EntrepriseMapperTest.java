package job.service.mapper;

import static job.domain.EntrepriseAsserts.*;
import static job.domain.EntrepriseTestSamples.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EntrepriseMapperTest {

    @Autowired
    private EntrepriseMapper entrepriseMapper;

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEntrepriseSample1();
        var actual = entrepriseMapper.toEntity(entrepriseMapper.toDto(expected));
        assertEntrepriseAllPropertiesEquals(expected, actual);
    }
}
