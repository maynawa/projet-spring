package job.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A PosterCv.
 */
@Entity
@Table(name = "poster_cv")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PosterCv implements Serializable {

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

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "postes", "entreprises", "offres" }, allowSetters = true)
    private Domaine domaine;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "candidatures", "cvPostes" }, allowSetters = true)
    private Candidat candidat;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public PosterCv id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCv() {
        return this.cv;
    }

    public PosterCv cv(String cv) {
        this.setCv(cv);
        return this;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }

    public String getLettreMotivation() {
        return this.lettreMotivation;
    }

    public PosterCv lettreMotivation(String lettreMotivation) {
        this.setLettreMotivation(lettreMotivation);
        return this;
    }

    public void setLettreMotivation(String lettreMotivation) {
        this.lettreMotivation = lettreMotivation;
    }

    public Domaine getDomaine() {
        return this.domaine;
    }

    public void setDomaine(Domaine domaine) {
        this.domaine = domaine;
    }

    public PosterCv domaine(Domaine domaine) {
        this.setDomaine(domaine);
        return this;
    }

    public Candidat getCandidat() {
        return this.candidat;
    }

    public void setCandidat(Candidat candidat) {
        this.candidat = candidat;
    }

    public PosterCv candidat(Candidat candidat) {
        this.setCandidat(candidat);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PosterCv)) {
            return false;
        }
        return getId() != null && getId().equals(((PosterCv) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PosterCv{" +
            "id=" + getId() +
            ", cv='" + getCv() + "'" +
            ", lettreMotivation='" + getLettreMotivation() + "'" +
            "}";
    }
}
