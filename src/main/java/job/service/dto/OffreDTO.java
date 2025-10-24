package job.service.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import job.domain.enumeration.NiveauEtude;
import job.domain.enumeration.TypeContrat;

/**
 * A DTO for the {@link job.domain.Offre} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OffreDTO implements Serializable {

    private Long id;

    @NotNull
    private String titre;

    private String photo;

    @NotNull
    private TypeContrat contrat;

    private NiveauEtude niveauEtude;

    @NotNull
    private LocalDate datePublication;

    @NotNull
    private LocalDate dateExpiration;

    private String entrepriseEmail;


    @AssertTrue(message = "La date d'expiration doit être postérieure à la date de publication")
    public boolean isDateValide() {
        return datePublication != null && dateExpiration != null && dateExpiration.isAfter(datePublication);
    }


    @NotNull
    private EntrepriseDTO entreprise;

    @NotNull
    private Set<DomaineDTO> domaines = new HashSet<>();

    @NotNull
    private Set<SecteurDTO> secteurs = new HashSet<>();

    private Set<String> nomsDomaines;
    private Set<String> nomsSecteurs;

    public Set<String> getNomsDomaines() {
        return nomsDomaines;
    }

    public void setNomsDomaines(Set<String> nomsDomaines) {
        this.nomsDomaines = nomsDomaines;
    }
    public Set<String> getNomsSecteurs() {
        return nomsSecteurs;
    }
    public void setNomsSecteurs(Set<String> nomsSecteurs) {
        this.nomsSecteurs = nomsSecteurs;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public TypeContrat getContrat() {
        return contrat;
    }

    public void setContrat(TypeContrat contrat) {
        this.contrat = contrat;
    }

    public NiveauEtude getNiveauEtude() {
        return niveauEtude;
    }

    public void setNiveauEtude(NiveauEtude niveauEtude) {
        this.niveauEtude = niveauEtude;
    }

    public LocalDate getDatePublication() {
        return datePublication;
    }

    public void setDatePublication(LocalDate datePublication) {
        this.datePublication = datePublication;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public String getEntrepriseEmail() {
        return entrepriseEmail;
    }

    public void setEntrepriseEmail(String entrepriseEmail) {
        this.entrepriseEmail = entrepriseEmail;
    }

    public EntrepriseDTO getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(EntrepriseDTO entreprise) {
        this.entreprise = entreprise;
    }

    public Set<DomaineDTO> getDomaines() {
        return domaines;
    }

    public void setDomaines(Set<DomaineDTO> domaines) {
        this.domaines = domaines;
    }

    public Set<SecteurDTO> getSecteurs() {
        return secteurs;
    }

    public void setSecteurs(Set<SecteurDTO> secteurs) {
        this.secteurs = secteurs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OffreDTO)) {
            return false;
        }

        OffreDTO offreDTO = (OffreDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, offreDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OffreDTO{" +
            "id=" + getId() +
            ", titre='" + getTitre() + "'" +
            ", photo='" + getPhoto() + "'" +
            ", contrat='" + getContrat() + "'" +
            ", niveauEtude='" + getNiveauEtude() + "'" +
            ", datePublication='" + getDatePublication() + "'" +
            ", dateExpiration='" + getDateExpiration() + "'" +
            ", entreprise=" + getEntreprise() +
            ", domaines=" + getDomaines() +
            ", secteurs=" + getSecteurs() +
            "}";
    }
}
