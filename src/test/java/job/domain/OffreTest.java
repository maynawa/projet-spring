package job.domain;

import static job.domain.CandidatureTestSamples.*;
import static job.domain.DomaineTestSamples.*;
import static job.domain.EntrepriseTestSamples.*;
import static job.domain.OffreTestSamples.*;
import static job.domain.SecteurTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OffreTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Offre.class);
        Offre offre1 = getOffreSample1();
        Offre offre2 = new Offre();
        assertThat(offre1).isNotEqualTo(offre2);

        offre2.setId(offre1.getId());
        assertThat(offre1).isEqualTo(offre2);

        offre2 = getOffreSample2();
        assertThat(offre1).isNotEqualTo(offre2);
    }

    @Test
    void entrepriseTest() {
        Offre offre = getOffreRandomSampleGenerator();
        Entreprise entrepriseBack = getEntrepriseRandomSampleGenerator();

        offre.setEntreprise(entrepriseBack);
        assertThat(offre.getEntreprise()).isEqualTo(entrepriseBack);

        offre.entreprise(null);
        assertThat(offre.getEntreprise()).isNull();
    }

    @Test
    void domainesTest() {
        Offre offre = getOffreRandomSampleGenerator();
        Domaine domaineBack = getDomaineRandomSampleGenerator();

        offre.addDomaines(domaineBack);
        assertThat(offre.getDomaines()).containsOnly(domaineBack);

        offre.removeDomaines(domaineBack);
        assertThat(offre.getDomaines()).doesNotContain(domaineBack);

        offre.domaines(new HashSet<>(Set.of(domaineBack)));
        assertThat(offre.getDomaines()).containsOnly(domaineBack);

        offre.setDomaines(new HashSet<>());
        assertThat(offre.getDomaines()).doesNotContain(domaineBack);
    }

    @Test
    void secteursTest() {
        Offre offre = getOffreRandomSampleGenerator();
        Secteur secteurBack = getSecteurRandomSampleGenerator();

        offre.addSecteurs(secteurBack);
        assertThat(offre.getSecteurs()).containsOnly(secteurBack);

        offre.removeSecteurs(secteurBack);
        assertThat(offre.getSecteurs()).doesNotContain(secteurBack);

        offre.secteurs(new HashSet<>(Set.of(secteurBack)));
        assertThat(offre.getSecteurs()).containsOnly(secteurBack);

        offre.setSecteurs(new HashSet<>());
        assertThat(offre.getSecteurs()).doesNotContain(secteurBack);
    }

    @Test
    void candidaturesTest() {
        Offre offre = getOffreRandomSampleGenerator();
        Candidature candidatureBack = getCandidatureRandomSampleGenerator();

        offre.addCandidatures(candidatureBack);
        assertThat(offre.getCandidatures()).containsOnly(candidatureBack);
        assertThat(candidatureBack.getOffre()).isEqualTo(offre);

        offre.removeCandidatures(candidatureBack);
        assertThat(offre.getCandidatures()).doesNotContain(candidatureBack);
        assertThat(candidatureBack.getOffre()).isNull();

        offre.candidatures(new HashSet<>(Set.of(candidatureBack)));
        assertThat(offre.getCandidatures()).containsOnly(candidatureBack);
        assertThat(candidatureBack.getOffre()).isEqualTo(offre);

        offre.setCandidatures(new HashSet<>());
        assertThat(offre.getCandidatures()).doesNotContain(candidatureBack);
        assertThat(candidatureBack.getOffre()).isNull();
    }
}
