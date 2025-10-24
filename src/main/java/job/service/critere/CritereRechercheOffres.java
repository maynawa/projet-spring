// 1. CritereRechercheOffres.java - DTO mis à jour
package job.service.critere;

import java.util.List;

import job.domain.enumeration.NiveauEtude;
import job.domain.enumeration.TypeContrat;

public class CritereRechercheOffres {
    private List<String> domaines;
    private List<String> secteurs;
    private NiveauEtude niveauEtude;
    private TypeContrat typeContrat;
    private String region;
    private String motCle;
    private Long entrepriseId; // Remplacé email par ID

    public CritereRechercheOffres() {}

    public CritereRechercheOffres(List<String> domaines, List<String> secteurs,
                                  NiveauEtude niveauEtude, TypeContrat typeContrat,
                                  String region, String motCle, Long entrepriseId) {
        this.domaines = domaines;
        this.secteurs = secteurs;
        this.niveauEtude = niveauEtude;
        this.typeContrat = typeContrat;
        this.region = region;
        this.motCle = motCle;
        this.entrepriseId = entrepriseId;
    }

    // Getters / Setters
    public List<String> getDomaines() { return domaines; }
    public void setDomaines(List<String> domaines) { this.domaines = domaines; }

    public List<String> getSecteurs() { return secteurs; }
    public void setSecteurs(List<String> secteurs) { this.secteurs = secteurs; }

    public NiveauEtude getNiveauEtude() { return niveauEtude; }
    public void setNiveauEtude(NiveauEtude niveauEtude) { this.niveauEtude = niveauEtude; }

    public TypeContrat getTypeContrat() { return typeContrat; }
    public void setTypeContrat(TypeContrat typeContrat) { this.typeContrat = typeContrat; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getMotCle() { return motCle; }
    public void setMotCle(String motCle) { this.motCle = motCle; }

    public Long getEntrepriseId() { return entrepriseId; }
    public void setEntrepriseId(Long entrepriseId) { this.entrepriseId = entrepriseId; }
}
