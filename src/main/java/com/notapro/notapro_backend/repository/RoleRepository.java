package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour la gestion des rôles
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Recherche un rôle par son libellé
     * @param libelle le libellé du rôle
     * @return le rôle trouvé ou vide
     */
    Optional<Role> findByLibelle(String libelle);
}

