package job.web.rest;

import job.domain.Candidat;
import job.repository.CandidatRepository;
import job.security.jwt.JWTUtil;
import job.web.rest.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/candidat/auth")
public class CandidatAuthController {

    private final CandidatRepository candidatRepository;
    private final JWTUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public CandidatAuthController(CandidatRepository candidatRepository, JWTUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.candidatRepository = candidatRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (candidatRepository.findByEmail(request.email).isPresent()) {
            return ResponseEntity.badRequest().body("Email déjà utilisé");
        }

        Candidat candidat = new Candidat();
        candidat.setPrenom(request.prenom);
        candidat.setNom(request.nom);
        candidat.setTelephone(request.telephone);
        candidat.setEmail(request.email);
        candidat.setMotDePasse(passwordEncoder.encode(request.motDePasse));
        candidat.setRole(job.domain.enumeration.Role.CANDIDAT);
        candidatRepository.save(candidat);

        String token = jwtUtil.generateToken(candidat.getEmail(), "CANDIDAT");
        return ResponseEntity.ok(new AuthResponse(token, "CANDIDAT",candidat.getId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<Candidat> candidatOpt = candidatRepository.findByEmail(request.email);
        if (candidatOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Email invalide");
        }

        Candidat candidat = candidatOpt.get();
        if (!passwordEncoder.matches(request.motDePasse, candidat.getMotDePasse())) {
            return ResponseEntity.badRequest().body("Mot de passe invalide");
        }

        String token = jwtUtil.generateToken(candidat.getEmail(), "CANDIDAT");
        return ResponseEntity.ok(new AuthResponse(token, "CANDIDAT",candidat.getId()));
    }
}
