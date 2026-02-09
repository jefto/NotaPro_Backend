package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion des élèves
 */
@Repository
public interface EleveRepository extends JpaRepository<Eleve, Long> {

    /**
     * Recherche tous les élèves d'un parent (enfants)
     * @param parentId l'identifiant du parent
     * @return la liste des élèves du parent
     */
    List<Eleve> findByParentId(Long parentId);

    /**
     * Recherche tous les élèves d'une classe via leurs inscriptions
     * @param classeId l'identifiant de la classe
     * @return la liste des élèves de la classe
     */
    @Query("SELECT DISTINCT e FROM Eleve e " +
           "JOIN e.inscriptions i " +
           "JOIN i.anneeScolaire a " +
           "WHERE i.statut = 'VALIDE' " +
           "AND a.id = (SELECT MAX(as2.id) FROM AnneeScolaire as2)")
    List<Eleve> findElevesInscritsAnneeEnCours();

    /**
     * Recherche les élèves par nom ou prénom (recherche partielle)
     * @param nom le nom à rechercher
     * @param prenom le prénom à rechercher
     * @return la liste des élèves correspondants
     */
    List<Eleve> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);
}

