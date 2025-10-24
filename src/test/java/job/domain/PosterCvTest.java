package job.domain;

import static job.domain.CandidatTestSamples.*;
import static job.domain.DomaineTestSamples.*;
import static job.domain.PosterCvTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PosterCvTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PosterCv.class);
        PosterCv posterCv1 = getPosterCvSample1();
        PosterCv posterCv2 = new PosterCv();
        assertThat(posterCv1).isNotEqualTo(posterCv2);

        posterCv2.setId(posterCv1.getId());
        assertThat(posterCv1).isEqualTo(posterCv2);

        posterCv2 = getPosterCvSample2();
        assertThat(posterCv1).isNotEqualTo(posterCv2);
    }

    @Test
    void domaineTest() {
        PosterCv posterCv = getPosterCvRandomSampleGenerator();
        Domaine domaineBack = getDomaineRandomSampleGenerator();

        posterCv.setDomaine(domaineBack);
        assertThat(posterCv.getDomaine()).isEqualTo(domaineBack);

        posterCv.domaine(null);
        assertThat(posterCv.getDomaine()).isNull();
    }

    @Test
    void candidatTest() {
        PosterCv posterCv = getPosterCvRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        posterCv.setCandidat(candidatBack);
        assertThat(posterCv.getCandidat()).isEqualTo(candidatBack);

        posterCv.candidat(null);
        assertThat(posterCv.getCandidat()).isNull();
    }
}
