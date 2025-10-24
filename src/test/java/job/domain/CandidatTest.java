package job.domain;

import static job.domain.CandidatTestSamples.*;
import static job.domain.CandidatureTestSamples.*;
import static job.domain.PosterCvTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CandidatTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Candidat.class);
        Candidat candidat1 = getCandidatSample1();
        Candidat candidat2 = new Candidat();
        assertThat(candidat1).isNotEqualTo(candidat2);

        candidat2.setId(candidat1.getId());
        assertThat(candidat1).isEqualTo(candidat2);

        candidat2 = getCandidatSample2();
        assertThat(candidat1).isNotEqualTo(candidat2);
    }

    @Test
    void candidaturesTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        Candidature candidatureBack = getCandidatureRandomSampleGenerator();

        candidat.addCandidatures(candidatureBack);
        assertThat(candidat.getCandidatures()).containsOnly(candidatureBack);
        assertThat(candidatureBack.getCandidat()).isEqualTo(candidat);

        candidat.removeCandidatures(candidatureBack);
        assertThat(candidat.getCandidatures()).doesNotContain(candidatureBack);
        assertThat(candidatureBack.getCandidat()).isNull();

        candidat.candidatures(new HashSet<>(Set.of(candidatureBack)));
        assertThat(candidat.getCandidatures()).containsOnly(candidatureBack);
        assertThat(candidatureBack.getCandidat()).isEqualTo(candidat);

        candidat.setCandidatures(new HashSet<>());
        assertThat(candidat.getCandidatures()).doesNotContain(candidatureBack);
        assertThat(candidatureBack.getCandidat()).isNull();
    }

    @Test
    void cvPostesTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        PosterCv posterCvBack = getPosterCvRandomSampleGenerator();

        candidat.addCvPostes(posterCvBack);
        assertThat(candidat.getCvPostes()).containsOnly(posterCvBack);
        assertThat(posterCvBack.getCandidat()).isEqualTo(candidat);

        candidat.removeCvPostes(posterCvBack);
        assertThat(candidat.getCvPostes()).doesNotContain(posterCvBack);
        assertThat(posterCvBack.getCandidat()).isNull();

        candidat.cvPostes(new HashSet<>(Set.of(posterCvBack)));
        assertThat(candidat.getCvPostes()).containsOnly(posterCvBack);
        assertThat(posterCvBack.getCandidat()).isEqualTo(candidat);

        candidat.setCvPostes(new HashSet<>());
        assertThat(candidat.getCvPostes()).doesNotContain(posterCvBack);
        assertThat(posterCvBack.getCandidat()).isNull();
    }
}
