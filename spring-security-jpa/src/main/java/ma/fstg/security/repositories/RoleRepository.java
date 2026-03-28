package ma.fstg.security.repositories;

import ma.fstg.security.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    // Trouver un rôle par son nom (ex: "ROLE_ADMIN")
    Role findByName(String name);
}