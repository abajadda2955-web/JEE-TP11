package ma.fstg.security.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Le nom d'utilisateur - doit être unique dans la base
    private String username;

    // Le mot de passe encodé avec BCrypt
    private String password;

    // Permet de désactiver un compte sans le supprimer
    private boolean active;

    // Un utilisateur peut avoir plusieurs rôles
    // EAGER = charge les rôles immédiatement avec l'utilisateur (Spring Security en a besoin)
    @ManyToMany(fetch = FetchType.EAGER)
    private Collection<Role> roles = new ArrayList<>();
}