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
 * A Candidat.
 */
@Entity
@Table(name = "candidat")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Candidat implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "prenom", nullable = false)
    private String prenom;

    @NotNull
    @Column(name = "nom", nullable = false)
    private String nom;

    @NotNull
    @Column(name = "telephone", nullable = false)
    @Pattern(regexp = "^(?:\\+221)?7\\d{8}$", message = "Le numéro de téléphone doit être un numéro sénégalais valide (ex: 77xxxxxxx ou +22177xxxxxxx)")
    private String telephone;

    @NotNull
    @Size(max = 191)
    @Column(name = "email", length = 191, nullable = false, unique = true)
    private String email;

    @NotNull
    @Size(max = 255)
    @Column(name = "mot_de_passe", length = 255, nullable = false)
    private String motDePasse;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "candidat")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "offre", "candidat", "entreprise" }, allowSetters = true)
    private Set<Candidature> candidatures = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "candidat")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "domaine", "candidat" }, allowSetters = true)
    private Set<PosterCv> cvPostes = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Candidat id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrenom() {
        return this.prenom;
    }

    public Candidat prenom(String prenom) {
        this.setPrenom(prenom);
        return this;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return this.nom;
    }

    public Candidat nom(String nom) {
        this.setNom(nom);
        return this;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public Candidat telephone(String telephone) {
        this.setTelephone(telephone);
        return this;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return this.email;
    }

    public Candidat email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return this.motDePasse;
    }

    public Candidat motDePasse(String motDePasse) {
        this.setMotDePasse(motDePasse);
        return this;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Role getRole() {
        return this.role;
    }

    public Candidat role(Role role) {
        this.setRole(role);
        return this;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Set<Candidature> getCandidatures() {
        return this.candidatures;
    }

    public void setCandidatures(Set<Candidature> candidatures) {
        if (this.candidatures != null) {
            this.candidatures.forEach(i -> i.setCandidat(null));
        }
        if (candidatures != null) {
            candidatures.forEach(i -> i.setCandidat(this));
        }
        this.candidatures = candidatures;
    }

    public Candidat candidatures(Set<Candidature> candidatures) {
        this.setCandidatures(candidatures);
        return this;
    }

    public Candidat addCandidatures(Candidature candidature) {
        this.candidatures.add(candidature);
        candidature.setCandidat(this);
        return this;
    }

    public Candidat removeCandidatures(Candidature candidature) {
        this.candidatures.remove(candidature);
        candidature.setCandidat(null);
        return this;
    }

    public Set<PosterCv> getCvPostes() {
        return this.cvPostes;
    }

    public void setCvPostes(Set<PosterCv> posterCvs) {
        if (this.cvPostes != null) {
            this.cvPostes.forEach(i -> i.setCandidat(null));
        }
        if (posterCvs != null) {
            posterCvs.forEach(i -> i.setCandidat(this));
        }
        this.cvPostes = posterCvs;
    }

    public Candidat cvPostes(Set<PosterCv> posterCvs) {
        this.setCvPostes(posterCvs);
        return this;
    }

    public Candidat addCvPostes(PosterCv posterCv) {
        this.cvPostes.add(posterCv);
        posterCv.setCandidat(this);
        return this;
    }

    public Candidat removeCvPostes(PosterCv posterCv) {
        this.cvPostes.remove(posterCv);
        posterCv.setCandidat(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Candidat)) {
            return false;
        }
        return getId() != null && getId().equals(((Candidat) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Candidat{" +
            "id=" + getId() +
            ", prenom='" + getPrenom() + "'" +
            ", nom='" + getNom() + "'" +
            ", telephone='" + getTelephone() + "'" +
            ", email='" + getEmail() + "'" +
            ", motDePasse='" + getMotDePasse() + "'" +
            ", role='" + getRole() + "'" +
            "}";
    }
}
