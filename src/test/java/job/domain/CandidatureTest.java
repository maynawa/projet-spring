package job.domain;

import static job.domain.CandidatTestSamples.*;
import static job.domain.CandidatureTestSamples.*;
import static job.domain.EntrepriseTestSamples.*;
import static job.domain.OffreTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CandidatureTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Candidature.class);
        Candidature candidature1 = getCandidatureSample1();
        Candidature candidature2 = new Candidature();
        assertThat(candidature1).isNotEqualTo(candidature2);

        candidature2.setId(candidature1.getId());
        assertThat(candidature1).isEqualTo(candidature2);

        candidature2 = getCandidatureSample2();
        assertThat(candidature1).isNotEqualTo(candidature2);
    }

    @Test
    void offreTest() {
        Candidature candidature = getCandidatureRandomSampleGenerator();
        Offre offreBack = getOffreRandomSampleGenerator();

        candidature.setOffre(offreBack);
        assertThat(candidature.getOffre()).isEqualTo(offreBack);

        candidature.offre(null);
        assertThat(candidature.getOffre()).isNull();
    }

    @Test
    void candidatTest() {
        Candidature candidature = getCandidatureRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        candidature.setCandidat(candidatBack);
        assertThat(candidature.getCandidat()).isEqualTo(candidatBack);

        candidature.candidat(null);
        assertThat(candidature.getCandidat()).isNull();
    }

    @Test
    void entrepriseTest() {
        Candidature candidature = getCandidatureRandomSampleGenerator();
        Entreprise entrepriseBack = getEntrepriseRandomSampleGenerator();

        candidature.setEntreprise(entrepriseBack);
        assertThat(candidature.getEntreprise()).isEqualTo(entrepriseBack);

        candidature.entreprise(null);
        assertThat(candidature.getEntreprise()).isNull();
    }
}
