package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour la gestion des enseignants
 */
@Repository
public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {

    /**
     * Recherche un enseignant par son email
     * @param email l'email de l'enseignant
     * @return l'enseignant trouvé ou vide
     */
    Optional<Enseignant> findByEmail(String email);

    /**
     * Vérifie si un email existe déjà
     * @param email l'email à vérifier
     * @return true si l'email existe, false sinon
     */
    boolean existsByEmail(String email);
}

