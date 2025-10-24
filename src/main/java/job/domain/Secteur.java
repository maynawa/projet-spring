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
 * A Secteur.
 */
@Entity
@Table(name = "secteur")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Secteur implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "nom", nullable = false, unique = true)
    private String nom;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "secteurs")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "domaines", "secteurs", "offres", "candidaturesRecues" }, allowSetters = true)
    private Set<Entreprise> entreprises = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "secteurs")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "entreprise", "domaines", "secteurs", "candidatures" }, allowSetters = true)
    private Set<Offre> offres = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Secteur id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return this.nom;
    }

    public Secteur nom(String nom) {
        this.setNom(nom);
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Set<Entreprise> getEntreprises() {
        return this.entreprises;
    }

    public void setEntreprises(Set<Entreprise> entreprises) {
        if (this.entreprises != null) {
            this.entreprises.forEach(i -> i.removeSecteurs(this));
        }
        if (entreprises != null) {
            entreprises.forEach(i -> i.addSecteurs(this));
        }
        this.entreprises = entreprises;
    }

    public Secteur entreprises(Set<Entreprise> entreprises) {
        this.setEntreprises(entreprises);
        return this;
    }

    public Secteur addEntreprises(Entreprise entreprise) {
        this.entreprises.add(entreprise);
        entreprise.getSecteurs().add(this);
        return this;
    }

    public Secteur removeEntreprises(Entreprise entreprise) {
        this.entreprises.remove(entreprise);
        entreprise.getSecteurs().remove(this);
        return this;
    }

    public Set<Offre> getOffres() {
        return this.offres;
    }

    public void setOffres(Set<Offre> offres) {
        if (this.offres != null) {
            this.offres.forEach(i -> i.removeSecteurs(this));
        }
        if (offres != null) {
            offres.forEach(i -> i.addSecteurs(this));
        }
        this.offres = offres;
    }

    public Secteur offres(Set<Offre> offres) {
        this.setOffres(offres);
        return this;
    }

    public Secteur addOffres(Offre offre) {
        this.offres.add(offre);
        offre.getSecteurs().add(this);
        return this;
    }

    public Secteur removeOffres(Offre offre) {
        this.offres.remove(offre);
        offre.getSecteurs().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Secteur)) {
            return false;
        }
        return getId() != null && getId().equals(((Secteur) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Secteur{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            "}";
    }
}
