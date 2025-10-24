package job.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link job.domain.Secteur} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class SecteurDTO implements Serializable {

    private Long id;

    @NotNull
    private String nom;

    private Set<EntrepriseDTO> entreprises = new HashSet<>();

    private Set<OffreDTO> offres = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Set<EntrepriseDTO> getEntreprises() {
        return entreprises;
    }

    public void setEntreprises(Set<EntrepriseDTO> entreprises) {
        this.entreprises = entreprises;
    }

    public Set<OffreDTO> getOffres() {
        return offres;
    }

    public void setOffres(Set<OffreDTO> offres) {
        this.offres = offres;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SecteurDTO)) {
            return false;
        }

        SecteurDTO secteurDTO = (SecteurDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, secteurDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "SecteurDTO{" +
            "id=" + getId() +
            ", nom='" + getNom() + "'" +
            ", entreprises=" + getEntreprises() +
            ", offres=" + getOffres() +
            "}";
    }
}
