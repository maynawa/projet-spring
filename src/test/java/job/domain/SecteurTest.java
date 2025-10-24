package job.domain;

import static job.domain.EntrepriseTestSamples.*;
import static job.domain.OffreTestSamples.*;
import static job.domain.SecteurTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class SecteurTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Secteur.class);
        Secteur secteur1 = getSecteurSample1();
        Secteur secteur2 = new Secteur();
        assertThat(secteur1).isNotEqualTo(secteur2);

        secteur2.setId(secteur1.getId());
        assertThat(secteur1).isEqualTo(secteur2);

        secteur2 = getSecteurSample2();
        assertThat(secteur1).isNotEqualTo(secteur2);
    }

    @Test
    void entreprisesTest() {
        Secteur secteur = getSecteurRandomSampleGenerator();
        Entreprise entrepriseBack = getEntrepriseRandomSampleGenerator();

        secteur.addEntreprises(entrepriseBack);
        assertThat(secteur.getEntreprises()).containsOnly(entrepriseBack);
        assertThat(entrepriseBack.getSecteurs()).containsOnly(secteur);

        secteur.removeEntreprises(entrepriseBack);
        assertThat(secteur.getEntreprises()).doesNotContain(entrepriseBack);
        assertThat(entrepriseBack.getSecteurs()).doesNotContain(secteur);

        secteur.entreprises(new HashSet<>(Set.of(entrepriseBack)));
        assertThat(secteur.getEntreprises()).containsOnly(entrepriseBack);
        assertThat(entrepriseBack.getSecteurs()).containsOnly(secteur);

        secteur.setEntreprises(new HashSet<>());
        assertThat(secteur.getEntreprises()).doesNotContain(entrepriseBack);
        assertThat(entrepriseBack.getSecteurs()).doesNotContain(secteur);
    }

    @Test
    void offresTest() {
        Secteur secteur = getSecteurRandomSampleGenerator();
        Offre offreBack = getOffreRandomSampleGenerator();

        secteur.addOffres(offreBack);
        assertThat(secteur.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getSecteurs()).containsOnly(secteur);

        secteur.removeOffres(offreBack);
        assertThat(secteur.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getSecteurs()).doesNotContain(secteur);

        secteur.offres(new HashSet<>(Set.of(offreBack)));
        assertThat(secteur.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getSecteurs()).containsOnly(secteur);

        secteur.setOffres(new HashSet<>());
        assertThat(secteur.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getSecteurs()).doesNotContain(secteur);
    }
}
