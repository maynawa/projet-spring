package job.web.rest;

import job.domain.Entreprise;
import job.domain.Domaine;
import job.domain.Secteur;
import job.repository.EntrepriseRepository;
import job.repository.DomaineRepository;
import job.repository.SecteurRepository;
import job.security.jwt.JWTUtil;
import job.web.rest.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Set;
import java.util.HashSet;

@RestController
@RequestMapping("/api/entreprise/auth")
public class EntrepriseAuthController {

    private final EntrepriseRepository entrepriseRepository;
    private final DomaineRepository domaineRepository;
    private final SecteurRepository secteurRepository;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public EntrepriseAuthController(
            EntrepriseRepository entrepriseRepository,
            DomaineRepository domaineRepository,
            SecteurRepository secteurRepository,
            JWTUtil jwtUtil,
            PasswordEncoder passwordEncoder) {
        this.entrepriseRepository = entrepriseRepository;
        this.domaineRepository = domaineRepository;
        this.secteurRepository = secteurRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    @SuppressWarnings("CallToPrintStackTrace")
    public ResponseEntity<?> register(@RequestBody EntrepriseRegisterRequest request) {
        try {
            // Vérifier si l'email existe déjà
            if (entrepriseRepository.findByEmail(request.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Email déjà utilisé");
            }

            // Créer l'entreprise
            Entreprise entreprise = new Entreprise();
            entreprise.setNom(request.getNom());
            entreprise.setAdresse(request.getAdresse());
            entreprise.setRegion(request.getRegion());
            entreprise.setEmail(request.getEmail());
            entreprise.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
            entreprise.setRole(job.domain.enumeration.Role.ENTREPRISE);

            // Traiter les domaines
            Set<Domaine> domaines = new HashSet<>();
            if (request.getDomaines() != null && !request.getDomaines().isEmpty()) {
                for (DomaineRef domaineRef : request.getDomaines()) {
                    Domaine domaine = null;

                    // Recherche par ID en priorité
                    if (domaineRef.getId() != null) {
                        Optional<Domaine> domaineOpt = domaineRepository.findById(domaineRef.getId());
                        if (domaineOpt.isPresent()) {
                            domaine = domaineOpt.get();
                        } else {
                            return ResponseEntity.badRequest()
                                .body("Domaine avec ID " + domaineRef.getId() + " non trouvé");
                        }
                    }
                    // Sinon recherche par nom
                    else if (domaineRef.getNom() != null && !domaineRef.getNom().trim().isEmpty()) {
                        Optional<Domaine> domaineOpt = domaineRepository.findByNomIgnoreCase(domaineRef.getNom().trim());
                        if (domaineOpt.isPresent()) {
                            domaine = domaineOpt.get();
                        } else {
                            return ResponseEntity.badRequest()
                                .body("Domaine '" + domaineRef.getNom() + "' non trouvé");
                        }
                    }

                    if (domaine != null) {
                        domaines.add(domaine);
                    }
                }
            }
            entreprise.setDomaines(domaines);

            // Traiter les secteurs
            Set<Secteur> secteurs = new HashSet<>();
            if (request.getSecteurs() != null && !request.getSecteurs().isEmpty()) {
                for (SecteurRef secteurRef : request.getSecteurs()) {
                    Secteur secteur = null;

                    // Recherche par ID en priorité
                    if (secteurRef.getId() != null) {
                        Optional<Secteur> secteurOpt = secteurRepository.findById(secteurRef.getId());
                        if (secteurOpt.isPresent()) {
                            secteur = secteurOpt.get();
                        } else {
                            return ResponseEntity.badRequest()
                                .body("Secteur avec ID " + secteurRef.getId() + " non trouvé");
                        }
                    }
                    // Sinon recherche par nom
                    else if (secteurRef.getNom() != null && !secteurRef.getNom().trim().isEmpty()) {
                        Optional<Secteur> secteurOpt = secteurRepository.findByNomIgnoreCase(secteurRef.getNom().trim());
                        if (secteurOpt.isPresent()) {
                            secteur = secteurOpt.get();
                        } else {
                            return ResponseEntity.badRequest()
                                .body("Secteur '" + secteurRef.getNom() + "' non trouvé");
                        }
                    }

                    if (secteur != null) {
                        secteurs.add(secteur);
                    }
                }
            }
            entreprise.setSecteurs(secteurs);

            // Sauvegarder l'entreprise
            entrepriseRepository.save(entreprise);

            // Générer le token
            String token = jwtUtil.generateToken(entreprise.getEmail(), "ENTREPRISE");
            return ResponseEntity.ok(new AuthResponse(token, "ENTREPRISE", entreprise.getId()));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erreur lors de l'inscription: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<Entreprise> entrepriseOpt = entrepriseRepository.findByEmail(request.email);
        if (entrepriseOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Email invalide");
        }

        Entreprise entreprise = entrepriseOpt.get();
        if (!passwordEncoder.matches(request.motDePasse, entreprise.getMotDePasse())) {
            return ResponseEntity.badRequest().body("Mot de passe invalide");
        }
        Long id = entreprise.getId();

        

        String token = jwtUtil.generateToken(entreprise.getEmail(), "ENTREPRISE");
        return ResponseEntity.ok(new AuthResponse(token, "ENTREPRISE", id));
    }
}