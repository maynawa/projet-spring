package job.security;

import job.domain.Candidat;
import job.repository.CandidatRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CandidatDetailsService implements UserDetailsService {

    private final CandidatRepository candidatRepository;

    public CandidatDetailsService(CandidatRepository candidatRepository) {
        this.candidatRepository = candidatRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Candidat candidat = candidatRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Candidat non trouvé : " + email));

        return new User(
            candidat.getEmail(),
            candidat.getMotDePasse(),
            java.util.List.of(new SimpleGrantedAuthority("ROLE_CANDIDAT"))
        );
    }
}
