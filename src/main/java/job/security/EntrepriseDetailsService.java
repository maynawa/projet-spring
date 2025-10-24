package job.security;

import job.domain.Entreprise;
import job.repository.EntrepriseRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class EntrepriseDetailsService implements UserDetailsService {

    private final EntrepriseRepository entrepriseRepository;

    public EntrepriseDetailsService(EntrepriseRepository entrepriseRepository) {
        this.entrepriseRepository = entrepriseRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Entreprise entreprise = entrepriseRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Entreprise non trouvée : " + email));

        return new User(
            entreprise.getEmail(),
            entreprise.getMotDePasse(),
            java.util.List.of(new SimpleGrantedAuthority("ROLE_ENTREPRISE"))
        );
    }
}
