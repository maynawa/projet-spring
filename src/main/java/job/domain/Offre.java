package job.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import job.domain.enumeration.NiveauEtude;
import job.domain.enumeration.TypeContrat;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Offre.
 */
@Entity
@Table(name = "offre")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Offre implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "titre", nullable = false)
    private String titre;

    @Column(name = "photo")
    private String photo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "contrat", nullable = false)
    private TypeContrat contrat;

    @Enumerated(EnumType.STRING)
    @Column(name = "niveau_etude")
    private NiveauEtude niveauEtude;

    @NotNull
    @Column(name = "date_publication", nullable = false)
    private LocalDate datePublication;

    @NotNull
    @Column(name = "date_expiration", nullable = false)
    private LocalDate dateExpiration;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "domaines", "secteurs", "offres", "candidaturesRecues" }, allowSetters = true)
    private Entreprise entreprise;

    @ManyToMany(fetch = FetchType.LAZY)
    @NotNull
    @JoinTable(
        name = "rel_offre__domaines",
        joinColumns = @JoinColumn(name = "offre_id"),
        inverseJoinColumns = @JoinColumn(name = "domaines_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "postes", "entreprises", "offres" }, allowSetters = true)
    private Set<Domaine> domaines = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @NotNull
    @JoinTable(
        name = "rel_offre__secteurs",
        joinColumns = @JoinColumn(name = "offre_id"),
        inverseJoinColumns = @JoinColumn(name = "secteurs_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "entreprises", "offres" }, allowSetters = true)
    private Set<Secteur> secteurs = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "offre")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "offre", "candidat", "entreprise" }, allowSetters = true)
    private Set<Candidature> candidatures = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Offre id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return this.titre;
    }

    public Offre titre(String titre) {
        this.setTitre(titre);
        return this;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getPhoto() {
        return this.photo;
    }

    public Offre photo(String photo) {
        this.setPhoto(photo);
        return this;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public TypeContrat getContrat() {
        return this.contrat;
    }

    public Offre contrat(TypeContrat contrat) {
        this.setContrat(contrat);
        return this;
    }

    public void setContrat(TypeContrat contrat) {
        this.contrat = contrat;
    }

    public NiveauEtude getNiveauEtude() {
        return this.niveauEtude;
    }

    public Offre niveauEtude(NiveauEtude niveauEtude) {
        this.setNiveauEtude(niveauEtude);
        return this;
    }

    public void setNiveauEtude(NiveauEtude niveauEtude) {
        this.niveauEtude = niveauEtude;
    }

    public LocalDate getDatePublication() {
        return this.datePublication;
    }

    public Offre datePublication(LocalDate datePublication) {
        this.setDatePublication(datePublication);
        return this;
    }

    public void setDatePublication(LocalDate datePublication) {
        this.datePublication = datePublication;
    }

    public LocalDate getDateExpiration() {
        return this.dateExpiration;
    }

    public Offre dateExpiration(LocalDate dateExpiration) {
        this.setDateExpiration(dateExpiration);
        return this;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public Entreprise getEntreprise() {
        return this.entreprise;
    }

    public void setEntreprise(Entreprise entreprise) {
        this.entreprise = entreprise;
    }

    public Offre entreprise(Entreprise entreprise) {
        this.setEntreprise(entreprise);
        return this;
    }

    public Set<Domaine> getDomaines() {
        return this.domaines;
    }

    public void setDomaines(Set<Domaine> domaines) {
        this.domaines = domaines;
    }

    public Offre domaines(Set<Domaine> domaines) {
        this.setDomaines(domaines);
        return this;
    }

    public Offre addDomaines(Domaine domaine) {
        this.domaines.add(domaine);
        return this;
    }

    public Offre removeDomaines(Domaine domaine) {
        this.domaines.remove(domaine);
        return this;
    }

    public Set<Secteur> getSecteurs() {
        return this.secteurs;
    }

    public void setSecteurs(Set<Secteur> secteurs) {
        this.secteurs = secteurs;
    }

    public Offre secteurs(Set<Secteur> secteurs) {
        this.setSecteurs(secteurs);
        return this;
    }

    public Offre addSecteurs(Secteur secteur) {
        this.secteurs.add(secteur);
        return this;
    }

    public Offre removeSecteurs(Secteur secteur) {
        this.secteurs.remove(secteur);
        return this;
    }

    public Set<Candidature> getCandidatures() {
        return this.candidatures;
    }

    public void setCandidatures(Set<Candidature> candidatures) {
        if (this.candidatures != null) {
            this.candidatures.forEach(i -> i.setOffre(null));
        }
        if (candidatures != null) {
            candidatures.forEach(i -> i.setOffre(this));
        }
        this.candidatures = candidatures;
    }

    public Offre candidatures(Set<Candidature> candidatures) {
        this.setCandidatures(candidatures);
        return this;
    }

    public Offre addCandidatures(Candidature candidature) {
        this.candidatures.add(candidature);
        candidature.setOffre(this);
        return this;
    }

    public Offre removeCandidatures(Candidature candidature) {
        this.candidatures.remove(candidature);
        candidature.setOffre(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Offre)) {
            return false;
        }
        return getId() != null && getId().equals(((Offre) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Offre{" +
            "id=" + getId() +
            ", titre='" + getTitre() + "'" +
            ", photo='" + getPhoto() + "'" +
            ", contrat='" + getContrat() + "'" +
            ", niveauEtude='" + getNiveauEtude() + "'" +
            ", datePublication='" + getDatePublication() + "'" +
            ", dateExpiration='" + getDateExpiration() + "'" +
            "}";
    }
}
