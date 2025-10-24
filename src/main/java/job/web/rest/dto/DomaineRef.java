// Dans job/web/rest/dto/DomaineRef.java
package job.web.rest.dto;

public class DomaineRef {
    private Long id;
    private String nom;

    public DomaineRef() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
