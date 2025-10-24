// Dans job/web/rest/dto/SecteurRef.java
package job.web.rest.dto;

public class SecteurRef {
    private Long id;
    private String nom;

    public SecteurRef() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
