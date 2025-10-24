package job.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link job.domain.PosterCv} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PosterCvDTO implements Serializable {

    private Long id;

    @NotNull
    private String cv;

    private String lettreMotivation;

    @NotNull
    private DomaineDTO domaine;

    @NotNull
    private CandidatDTO candidat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCv() {
        return cv;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }

    public String getLettreMotivation() {
        return lettreMotivation;
    }

    public void setLettreMotivation(String lettreMotivation) {
        this.lettreMotivation = lettreMotivation;
    }

    public DomaineDTO getDomaine() {
        return domaine;
    }

    public void setDomaine(DomaineDTO domaine) {
        this.domaine = domaine;
    }

    public CandidatDTO getCandidat() {
        return candidat;
    }

    public void setCandidat(CandidatDTO candidat) {
        this.candidat = candidat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PosterCvDTO)) {
            return false;
        }

        PosterCvDTO posterCvDTO = (PosterCvDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, posterCvDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PosterCvDTO{" +
            "id=" + getId() +
            ", cv='" + getCv() + "'" +
            ", lettreMotivation='" + getLettreMotivation() + "'" +
            ", domaine=" + getDomaine() +
            ", candidat=" + getCandidat() +
            "}";
    }
}
