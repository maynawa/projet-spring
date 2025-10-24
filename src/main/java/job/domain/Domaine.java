package job.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Domaine.
 */
@Entity
@Table(name = "domaine")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Domaine implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "nom", nullable = false, unique = true)
    private String nom;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "domaine")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "domaine", "candidat" }, allowSetters = true)
    private Set<PosterCv> postes = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "domaines")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "domaines", "secteurs", "offres", "candidaturesRecues" }, allowSetters = true)
    private Set<Entreprise> entreprises = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "domaines")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "entreprise", "domaines", "secteurs", "candidatures" }, allowSetters = true)
    private Set<Offre> offres = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Domaine id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return this.nom;
    }

    public Domaine nom(String nom) {
        this.setNom(nom);
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Set<PosterCv> getPostes() {
        return this.postes;
    }

    public void setPostes(Set<PosterCv> posterCvs) {
        if (this.postes != null) {
            this.postes.forEach(i -> i.setDomaine(null));
        }
        if (posterCvs != null) {
            posterCvs.forEach(i -> i.setDomaine(this));
        }
        this.postes = posterCvs;
    }

    public Domaine postes(Set<PosterCv> posterCvs) {
        this.setPostes(posterCvs);
        return this;
    }

    public Domaine addPostes(PosterCv posterCv) {
        this.postes.add(posterCv);
        posterCv.setDomaine(this);
        return this;
    }

    public Domaine removePostes(PosterCv posterCv) {
        this.postes.remove(posterCv);
        posterCv.setDomaine(null);
        return this;
    }

    public Set<Entreprise> getEntreprises() {
        return this.entreprises;
    }

    public void setEntreprises(Set<Entreprise> entreprises) {
        if (this.entreprises != null) {
            this.entreprises.forEach(i -> i.removeDomaines(this));
        }
        if (entreprises != null) {
            entreprises.forEach(i -> i.addDomaines(this));
        }
        this.entreprises = entreprises;
    }

    public Domaine entreprises(Set<Entreprise> entreprises) {
        this.setEntreprises(entreprises);
        return this;
    }

    public Domaine addEntreprises(Entreprise entreprise) {
        this.entreprises.add(entreprise);
        entreprise.getDomaines().add(this);
        return this;
    }

    public Domaine removeEntreprises(Entreprise entreprise) {
        this.entreprises.remove(entreprise);
        entreprise.getDomaines().remove(this);
        return this;
    }

    public Set<Offre> getOffres() {
        return this.offres;
    }

    public void setOffres(Set<Offre> offres) {
        if (this.offres != null) {
            this.offres.forEach(i -> i.removeDomaines(this));
        }
        if (offres != null) {
            offres.forEach(i -> i.addDomaines(this));
        }
        this.offres = offres;
    }

    public Domaine offres(Set<Offre> offres) {
        this.setOffres(offres);
        return this;
    }

    public Domaine addOffres(Offre offre) {
        this.offres.add(offre);
        offre.getDomaines().add(this);
        return this;
    }

    public Domaine removeOffres(Offre offre) {
        this.offres.remove(offre);
        offre.getDomaines().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Domaine)) {
            return false;
        }
        return getId() != null && getId().equals(((Domaine) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Domaine{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            "}";
    }
}
