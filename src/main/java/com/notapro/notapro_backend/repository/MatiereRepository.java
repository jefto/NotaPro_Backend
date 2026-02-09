package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion des matières
 * Note : L'ID est de type String
 */
@Repository
public interface MatiereRepository extends JpaRepository<Matiere, String> {

    /**
     * Recherche les matières obligatoires
     * @return la liste des matières obligatoires
     */
    List<Matiere> findByEstObligatoireTrue();

    /**
     * Recherche les matières optionnelles
     * @return la liste des matières optionnelles
     */
    List<Matiere> findByEstObligatoireFalse();

    /**
     * Recherche une matière par son nom
     * @param nom le nom de la matière
     * @return la liste des matières correspondantes
     */
    List<Matiere> findByNomContainingIgnoreCase(String nom);
}

