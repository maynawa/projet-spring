package job.domain;

import static job.domain.DomaineTestSamples.*;
import static job.domain.EntrepriseTestSamples.*;
import static job.domain.OffreTestSamples.*;
import static job.domain.PosterCvTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import job.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DomaineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Domaine.class);
        Domaine domaine1 = getDomaineSample1();
        Domaine domaine2 = new Domaine();
        assertThat(domaine1).isNotEqualTo(domaine2);

        domaine2.setId(domaine1.getId());
        assertThat(domaine1).isEqualTo(domaine2);

        domaine2 = getDomaineSample2();
        assertThat(domaine1).isNotEqualTo(domaine2);
    }

    @Test
    void postesTest() {
        Domaine domaine = getDomaineRandomSampleGenerator();
        PosterCv posterCvBack = getPosterCvRandomSampleGenerator();

        domaine.addPostes(posterCvBack);
        assertThat(domaine.getPostes()).containsOnly(posterCvBack);
        assertThat(posterCvBack.getDomaine()).isEqualTo(domaine);

        domaine.removePostes(posterCvBack);
        assertThat(domaine.getPostes()).doesNotContain(posterCvBack);
        assertThat(posterCvBack.getDomaine()).isNull();

        domaine.postes(new HashSet<>(Set.of(posterCvBack)));
        assertThat(domaine.getPostes()).containsOnly(posterCvBack);
        assertThat(posterCvBack.getDomaine()).isEqualTo(domaine);

        domaine.setPostes(new HashSet<>());
        assertThat(domaine.getPostes()).doesNotContain(posterCvBack);
        assertThat(posterCvBack.getDomaine()).isNull();
    }

    @Test
    void entreprisesTest() {
        Domaine domaine = getDomaineRandomSampleGenerator();
        Entreprise entrepriseBack = getEntrepriseRandomSampleGenerator();

        domaine.addEntreprises(entrepriseBack);
        assertThat(domaine.getEntreprises()).containsOnly(entrepriseBack);
        assertThat(entrepriseBack.getDomaines()).containsOnly(domaine);

        domaine.removeEntreprises(entrepriseBack);
        assertThat(domaine.getEntreprises()).doesNotContain(entrepriseBack);
        assertThat(entrepriseBack.getDomaines()).doesNotContain(domaine);

        domaine.entreprises(new HashSet<>(Set.of(entrepriseBack)));
        assertThat(domaine.getEntreprises()).containsOnly(entrepriseBack);
        assertThat(entrepriseBack.getDomaines()).containsOnly(domaine);

        domaine.setEntreprises(new HashSet<>());
        assertThat(domaine.getEntreprises()).doesNotContain(entrepriseBack);
        assertThat(entrepriseBack.getDomaines()).doesNotContain(domaine);
    }

    @Test
    void offresTest() {
        Domaine domaine = getDomaineRandomSampleGenerator();
        Offre offreBack = getOffreRandomSampleGenerator();

        domaine.addOffres(offreBack);
        assertThat(domaine.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getDomaines()).containsOnly(domaine);

        domaine.removeOffres(offreBack);
        assertThat(domaine.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getDomaines()).doesNotContain(domaine);

        domaine.offres(new HashSet<>(Set.of(offreBack)));
        assertThat(domaine.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getDomaines()).containsOnly(domaine);

        domaine.setOffres(new HashSet<>());
        assertThat(domaine.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getDomaines()).doesNotContain(domaine);
    }
}
