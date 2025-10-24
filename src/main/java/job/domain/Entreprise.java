package job.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import job.domain.enumeration.Role;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Entreprise.
 */
@Entity
@Table(name = "entreprise")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Entreprise implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "nom", nullable = false)
    private String nom;

    @NotNull
    @Column(name = "adresse", nullable = false)
    private String adresse;

    @NotNull
    @Column(name = "region", nullable = false)
    private String region;

    @NotNull
    @Size(max = 191)
    @Column(name = "email", length = 191, nullable = false, unique = true)
    @Pattern(regexp = ".*@recruteur.*", message = "L'email doit contenir '@recruteur'")
    private String email;

    @NotNull
    @Size(max = 255)
    @Column(name = "mot_de_passe", length = 255, nullable = false)
    private String motDePasse;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_entreprise__domaines",
        joinColumns = @JoinColumn(name = "entreprise_id"),
        inverseJoinColumns = @JoinColumn(name = "domaines_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "postes", "entreprises", "offres" }, allowSetters = true)
    private Set<Domaine> domaines = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_entreprise__secteurs",
        joinColumns = @JoinColumn(name = "entreprise_id"),
        inverseJoinColumns = @JoinColumn(name = "secteurs_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "entreprises", "offres" }, allowSetters = true)
    private Set<Secteur> secteurs = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "entreprise")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "entreprise", "domaines", "secteurs", "candidatures" }, allowSetters = true)
    private Set<Offre> offres = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "entreprise")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "offre", "candidat", "entreprise" }, allowSetters = true)
    private Set<Candidature> candidaturesRecues = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Entreprise id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return this.nom;
    }

    public Entreprise nom(String nom) {
        this.setNom(nom);
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return this.adresse;
    }

    public Entreprise adresse(String adresse) {
        this.setAdresse(adresse);
        return this;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getRegion() {
        return this.region;
    }

    public Entreprise region(String region) {
        this.setRegion(region);
        return this;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getEmail() {
        return this.email;
    }

    public Entreprise email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return this.motDePasse;
    }

    public Entreprise motDePasse(String motDePasse) {
        this.setMotDePasse(motDePasse);
        return this;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Role getRole() {
        return this.role;
    }

    public Entreprise role(Role role) {
        this.setRole(role);
        return this;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Set<Domaine> getDomaines() {
        return this.domaines;
    }

    public void setDomaines(Set<Domaine> domaines) {
        this.domaines = domaines;
    }

    public Entreprise domaines(Set<Domaine> domaines) {
        this.setDomaines(domaines);
        return this;
    }

    public Entreprise addDomaines(Domaine domaine) {
        this.domaines.add(domaine);
        return this;
    }

    public Entreprise removeDomaines(Domaine domaine) {
        this.domaines.remove(domaine);
        return this;
    }

    public Set<Secteur> getSecteurs() {
        return this.secteurs;
    }

    public void setSecteurs(Set<Secteur> secteurs) {
        this.secteurs = secteurs;
    }

    public Entreprise secteurs(Set<Secteur> secteurs) {
        this.setSecteurs(secteurs);
        return this;
    }

    public Entreprise addSecteurs(Secteur secteur) {
        this.secteurs.add(secteur);
        return this;
    }

    public Entreprise removeSecteurs(Secteur secteur) {
        this.secteurs.remove(secteur);
        return this;
    }

    public Set<Offre> getOffres() {
        return this.offres;
    }

    public void setOffres(Set<Offre> offres) {
        if (this.offres != null) {
            this.offres.forEach(i -> i.setEntreprise(null));
        }
        if (offres != null) {
            offres.forEach(i -> i.setEntreprise(this));
        }
        this.offres = offres;
    }

    public Entreprise offres(Set<Offre> offres) {
        this.setOffres(offres);
        return this;
    }

    public Entreprise addOffres(Offre offre) {
        this.offres.add(offre);
        offre.setEntreprise(this);
        return this;
    }

    public Entreprise removeOffres(Offre offre) {
        this.offres.remove(offre);
        offre.setEntreprise(null);
        return this;
    }

    public Set<Candidature> getCandidaturesRecues() {
        return this.candidaturesRecues;
    }

    public void setCandidaturesRecues(Set<Candidature> candidatures) {
        if (this.candidaturesRecues != null) {
            this.candidaturesRecues.forEach(i -> i.setEntreprise(null));
        }
        if (candidatures != null) {
            candidatures.forEach(i -> i.setEntreprise(this));
        }
        this.candidaturesRecues = candidatures;
    }

    public Entreprise candidaturesRecues(Set<Candidature> candidatures) {
        this.setCandidaturesRecues(candidatures);
        return this;
    }

    public Entreprise addCandidaturesRecues(Candidature candidature) {
        this.candidaturesRecues.add(candidature);
        candidature.setEntreprise(this);
        return this;
    }

    public Entreprise removeCandidaturesRecues(Candidature candidature) {
        this.candidaturesRecues.remove(candidature);
        candidature.setEntreprise(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Entreprise)) {
            return false;
        }
        return getId() != null && getId().equals(((Entreprise) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Entreprise{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            ", adresse='" + getAdresse() + "'" +
            ", region='" + getRegion() + "'" +
            ", email='" + getEmail() + "'" +
            ", motDePasse='" + getMotDePasse() + "'" +
            ", role='" + getRole() + "'" +
            "}";
    }

    public Object getLogin() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
