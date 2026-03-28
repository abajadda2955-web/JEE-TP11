package ma.fstg.security.repositories;

import ma.fstg.security.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository nous donne déjà : findAll(), save(), deleteById(), etc.
public interface UserRepository extends JpaRepository<User, Long> {

    // Méthode personnalisée : trouver un utilisateur par son nom
    // Spring Data JPA génère automatiquement la requête SQL
    Optional<User> findByUsername(String username);
}