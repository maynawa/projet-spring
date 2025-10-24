package job.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PosterCvDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PosterCvDTO.class);
        PosterCvDTO posterCvDTO1 = new PosterCvDTO();
        posterCvDTO1.setId(1L);
        PosterCvDTO posterCvDTO2 = new PosterCvDTO();
        assertThat(posterCvDTO1).isNotEqualTo(posterCvDTO2);
        posterCvDTO2.setId(posterCvDTO1.getId());
        assertThat(posterCvDTO1).isEqualTo(posterCvDTO2);
        posterCvDTO2.setId(2L);
        assertThat(posterCvDTO1).isNotEqualTo(posterCvDTO2);
        posterCvDTO1.setId(null);
        assertThat(posterCvDTO1).isNotEqualTo(posterCvDTO2);
    }
}
