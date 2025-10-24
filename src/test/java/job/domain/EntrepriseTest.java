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

class EntrepriseTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Entreprise.class);
        Entreprise entreprise1 = getEntrepriseSample1();
        Entreprise entreprise2 = new Entreprise();
        assertThat(entreprise1).isNotEqualTo(entreprise2);

        entreprise2.setId(entreprise1.getId());
        assertThat(entreprise1).isEqualTo(entreprise2);

        entreprise2 = getEntrepriseSample2();
        assertThat(entreprise1).isNotEqualTo(entreprise2);
    }

    @Test
    void domainesTest() {
        Entreprise entreprise = getEntrepriseRandomSampleGenerator();
        Domaine domaineBack = getDomaineRandomSampleGenerator();

        entreprise.addDomaines(domaineBack);
        assertThat(entreprise.getDomaines()).containsOnly(domaineBack);

        entreprise.removeDomaines(domaineBack);
        assertThat(entreprise.getDomaines()).doesNotContain(domaineBack);

        entreprise.domaines(new HashSet<>(Set.of(domaineBack)));
        assertThat(entreprise.getDomaines()).containsOnly(domaineBack);

        entreprise.setDomaines(new HashSet<>());
        assertThat(entreprise.getDomaines()).doesNotContain(domaineBack);
    }

    @Test
    void secteursTest() {
        Entreprise entreprise = getEntrepriseRandomSampleGenerator();
        Secteur secteurBack = getSecteurRandomSampleGenerator();

        entreprise.addSecteurs(secteurBack);
        assertThat(entreprise.getSecteurs()).containsOnly(secteurBack);

        entreprise.removeSecteurs(secteurBack);
        assertThat(entreprise.getSecteurs()).doesNotContain(secteurBack);

        entreprise.secteurs(new HashSet<>(Set.of(secteurBack)));
        assertThat(entreprise.getSecteurs()).containsOnly(secteurBack);

        entreprise.setSecteurs(new HashSet<>());
        assertThat(entreprise.getSecteurs()).doesNotContain(secteurBack);
    }

    @Test
    void offresTest() {
        Entreprise entreprise = getEntrepriseRandomSampleGenerator();
        Offre offreBack = getOffreRandomSampleGenerator();

        entreprise.addOffres(offreBack);
        assertThat(entreprise.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getEntreprise()).isEqualTo(entreprise);

        entreprise.removeOffres(offreBack);
        assertThat(entreprise.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getEntreprise()).isNull();

        entreprise.offres(new HashSet<>(Set.of(offreBack)));
        assertThat(entreprise.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getEntreprise()).isEqualTo(entreprise);

        entreprise.setOffres(new HashSet<>());
        assertThat(entreprise.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getEntreprise()).isNull();
    }

    @Test
    void candidaturesRecuesTest() {
        Entreprise entreprise = getEntrepriseRandomSampleGenerator();
        Candidature candidatureBack = getCandidatureRandomSampleGenerator();

        entreprise.addCandidaturesRecues(candidatureBack);
        assertThat(entreprise.getCandidaturesRecues()).containsOnly(candidatureBack);
        assertThat(candidatureBack.getEntreprise()).isEqualTo(entreprise);

        entreprise.removeCandidaturesRecues(candidatureBack);
        assertThat(entreprise.getCandidaturesRecues()).doesNotContain(candidatureBack);
        assertThat(candidatureBack.getEntreprise()).isNull();

        entreprise.candidaturesRecues(new HashSet<>(Set.of(candidatureBack)));
        assertThat(entreprise.getCandidaturesRecues()).containsOnly(candidatureBack);
        assertThat(candidatureBack.getEntreprise()).isEqualTo(entreprise);

        entreprise.setCandidaturesRecues(new HashSet<>());
        assertThat(entreprise.getCandidaturesRecues()).doesNotContain(candidatureBack);
        assertThat(candidatureBack.getEntreprise()).isNull();
    }
}
