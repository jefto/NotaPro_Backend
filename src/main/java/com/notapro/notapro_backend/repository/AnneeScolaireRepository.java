package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.AnneeScolaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour la gestion des années scolaires
 */
@Repository
public interface AnneeScolaireRepository extends JpaRepository<AnneeScolaire, Long> {

    /**
     * Recherche une année scolaire par son libellé
     * @param libelle le libellé de l'année (ex: "2025-2026")
     * @return l'année scolaire trouvée ou vide
     */
    Optional<AnneeScolaire> findByLibelle(String libelle);

    /**
     * Vérifie si un libellé d'année existe déjà
     * @param libelle le libellé à vérifier
     * @return true si le libellé existe, false sinon
     */
    boolean existsByLibelle(String libelle);

    /**
     * Recherche l'année scolaire en cours (la plus récente)
     * @return l'année scolaire en cours
     */
    @Query("SELECT a FROM AnneeScolaire a ORDER BY a.dateDebut DESC LIMIT 1")
    Optional<AnneeScolaire> findCurrentAnneeScolaire();

    /**
     * Recherche l'année scolaire la plus récente par ID
     * @return l'année scolaire avec l'ID le plus élevé
     */
    Optional<AnneeScolaire> findTopByOrderByIdDesc();
}

