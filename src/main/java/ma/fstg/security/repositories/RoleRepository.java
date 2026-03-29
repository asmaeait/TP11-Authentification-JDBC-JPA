package ma.fstg.security.repositories;

import ma.fstg.security.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository pour acceder aux roles en base de donnees
 */
public interface RoleRepository extends JpaRepository<Role, Long> {

    // Recherche un role par son nom exact
    Role findByName(String name);

    // Verifie si un role existe
    boolean existsByName(String name);
}