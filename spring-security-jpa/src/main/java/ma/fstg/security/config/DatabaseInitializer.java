package ma.fstg.security.config;

import ma.fstg.security.entities.Role;
import ma.fstg.security.entities.User;
import ma.fstg.security.repositories.RoleRepository;
import ma.fstg.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DatabaseInitializer {

    // CommandLineRunner = code exécuté au démarrage de l'application
    @Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, BCryptPasswordEncoder encoder) {
        return args -> {
            // On vérifie d'abord si la base est vide pour ne pas réinsérer à chaque fois
            if (roleRepo.count() == 0) {

                // Création des rôles
                Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN"));
                Role userRole = roleRepo.save(new Role(null, "ROLE_USER"));

                // Création de l'admin (avec les deux rôles)
                User admin = new User(
                        null,
                        "admin",
                        encoder.encode("1234"),  // Mot de passe encodé avec BCrypt
                        true,                    // Compte actif
                        List.of(adminRole, userRole)
                );

                // Création de l'utilisateur standard
                User user = new User(
                        null,
                        "user",
                        encoder.encode("1111"),
                        true,
                        List.of(userRole)
                );

                // Sauvegarde en base
                userRepo.saveAll(List.of(admin, user));

                System.out.println("✅ Données initiales insérées avec succès !");
            }
        };
    }
}