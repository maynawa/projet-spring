package job.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Candidature.
 */
@Entity
@Table(name = "candidature")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Candidature implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "cv", nullable = false)
    private String cv;

    @Column(name = "lettre_motivation")
    private String lettreMotivation;

    @Column(name = "date_candidature")
    private LocalDate dateCandidature;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "entreprise", "domaines", "secteurs", "candidatures" }, allowSetters = true)
    private Offre offre;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "candidatures", "cvPostes" }, allowSetters = true)
    private Candidat candidat;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "domaines", "secteurs", "offres", "candidaturesRecues" }, allowSetters = true)
    private Entreprise entreprise;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Candidature id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCv() {
        return this.cv;
    }

    public Candidature cv(String cv) {
        this.setCv(cv);
        return this;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }

    public String getLettreMotivation() {
        return this.lettreMotivation;
    }

    public Candidature lettreMotivation(String lettreMotivation) {
        this.setLettreMotivation(lettreMotivation);
        return this;
    }

    public void setLettreMotivation(String lettreMotivation) {
        this.lettreMotivation = lettreMotivation;
    }

    public LocalDate getDateCandidature() {
        return this.dateCandidature;
    }

    public Candidature dateCandidature(LocalDate dateCandidature) {
        this.setDateCandidature(dateCandidature);
        return this;
    }

    public void setDateCandidature(LocalDate dateCandidature) {
        this.dateCandidature = dateCandidature;
    }

    public Offre getOffre() {
        return this.offre;
    }

    public void setOffre(Offre offre) {
        this.offre = offre;
    }

    public Candidature offre(Offre offre) {
        this.setOffre(offre);
        return this;
    }

    public Candidat getCandidat() {
        return this.candidat;
    }

    public void setCandidat(Candidat candidat) {
        this.candidat = candidat;
    }

    public Candidature candidat(Candidat candidat) {
        this.setCandidat(candidat);
        return this;
    }

    public Entreprise getEntreprise() {
        return this.entreprise;
    }

    public void setEntreprise(Entreprise entreprise) {
        this.entreprise = entreprise;
    }

    public Candidature entreprise(Entreprise entreprise) {
        this.setEntreprise(entreprise);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Candidature)) {
            return false;
        }
        return getId() != null && getId().equals(((Candidature) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Candidature{" +
            "id=" + getId() +
            ", cv='" + getCv() + "'" +
            ", lettreMotivation='" + getLettreMotivation() + "'" +
            ", dateCandidature='" + getDateCandidature() + "'" +
            "}";
    }
}
