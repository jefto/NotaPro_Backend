package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour la gestion des parents
 */
@Repository
public interface ParentRepository extends JpaRepository<Parent, Long> {

    /**
     * Recherche un parent par son email
     * @param email l'email du parent
     * @return le parent trouvé ou vide
     */
    Optional<Parent> findByEmail(String email);

    /**
     * Vérifie si un email existe déjà
     * @param email l'email à vérifier
     * @return true si l'email existe, false sinon
     */
    boolean existsByEmail(String email);
}

