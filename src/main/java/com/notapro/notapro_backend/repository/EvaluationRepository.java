package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository pour la gestion des évaluations
 */
@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {

    /**
     * Recherche les évaluations d'une matière
     * @param matiereId l'identifiant de la matière
     * @return la liste des évaluations de la matière
     */
    List<Evaluation> findByMatiereId(String matiereId);

    /**
     * Recherche les évaluations d'une classe pour une matière via les affectations
     * @param classeId l'identifiant de la classe
     * @param matiereId l'identifiant de la matière
     * @return la liste des évaluations correspondantes
     */
    @Query("SELECT e FROM Evaluation e " +
           "WHERE e.matiere.id = :matiereId " +
           "AND EXISTS (SELECT a FROM Affectation a " +
           "            WHERE a.classe.id = :classeId " +
           "            AND a.matiere.id = :matiereId)")
    List<Evaluation> findByClasseIdAndMatiereId(@Param("classeId") Long classeId,
                                                 @Param("matiereId") String matiereId);

    /**
     * Recherche les évaluations entre deux dates
     * @param dateDebut la date de début
     * @param dateFin la date de fin
     * @return la liste des évaluations dans la période
     */
    List<Evaluation> findByDateEvaluationBetween(LocalDate dateDebut, LocalDate dateFin);

    /**
     * Recherche les évaluations d'une matière ordonnées par date
     * @param matiereId l'identifiant de la matière
     * @return la liste des évaluations triées par date décroissante
     */
    List<Evaluation> findByMatiereIdOrderByDateEvaluationDesc(String matiereId);
}

