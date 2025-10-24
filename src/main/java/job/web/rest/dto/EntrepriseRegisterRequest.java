// Dans job/web/rest/dto/EntrepriseRegisterRequest.java
package job.web.rest.dto;

import java.util.HashSet;
import java.util.Set;

public class EntrepriseRegisterRequest {
    private String nom;
    private String adresse;
    private String region;
    private String email;
    private String motDePasse;
    private Set<DomaineRef> domaines = new HashSet<>();
    private Set<SecteurRef> secteurs = new HashSet<>();

    // Constructeurs
    public EntrepriseRegisterRequest() {}

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public Set<DomaineRef> getDomaines() { return domaines; }
    public void setDomaines(Set<DomaineRef> domaines) { this.domaines = domaines; }

    public Set<SecteurRef> getSecteurs() { return secteurs; }
    public void setSecteurs(Set<SecteurRef> secteurs) { this.secteurs = secteurs; }
}
