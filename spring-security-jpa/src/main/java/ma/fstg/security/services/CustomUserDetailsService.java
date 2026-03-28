package ma.fstg.security.services;

import ma.fstg.security.entities.User;
import ma.fstg.security.repositories.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

// Ce service dit à Spring Security comment trouver un utilisateur dans notre base
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // Injection du repository par le constructeur
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Méthode obligatoire : Spring l'appelle quand un utilisateur essaie de se connecter
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1. On cherche l'utilisateur dans la base
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + username));

        // 2. On transforme notre User Spring Security en objet UserDetails qu'il comprend
        //    Les rôles sont convertis en GrantedAuthority (autorités)
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),           // le nom d'utilisateur
                user.getPassword(),           // le mot de passe encodé
                user.isActive(),              // compte actif ?
                true, true, true,             // compte non expiré, non verrouillé, etc.
                user.getRoles().stream()      // on convertit les rôles
                        .map(role -> new SimpleGrantedAuthority(role.getName()))
                        .collect(Collectors.toList())
        );
    }
}