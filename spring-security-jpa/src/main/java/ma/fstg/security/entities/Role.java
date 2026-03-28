package ma.fstg.security.entities;

import jakarta.persistence.*;
import lombok.*;

// Une entité JPA = une table dans la base de données
@Entity
// Lombok génère automatiquement getters, setters, constructeurs...
@Data          // génère getters, setters, toString, equals, hashCode
@NoArgsConstructor  // constructeur sans paramètres
@AllArgsConstructor // constructeur avec tous les paramètres
public class Role {

    @Id  // clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-incrémenté par MySQL
    private Long id;

    private String name;  // ex: "ROLE_ADMIN", "ROLE_USER"
}