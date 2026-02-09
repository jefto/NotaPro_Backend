package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion des notes
 */
@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    /**
     * Recherche les notes d'un élève (bulletin de l'élève)
     * @param eleveId l'identifiant de l'élève
     * @return la liste des notes de l'élève
     */
    List<Note> findByEleveIdEleve(Long eleveId);

    /**
     * Recherche les notes d'une évaluation
     * @param evaluationId l'identifiant de l'évaluation
     * @return la liste des notes de l'évaluation
     */
    List<Note> findByEvaluationId(Long evaluationId);

    /**
     * Recherche les notes d'un élève pour une matière spécifique
     * @param eleveId l'identifiant de l'élève
     * @param matiereId l'identifiant de la matière
     * @return la liste des notes correspondantes
     */
    @Query("SELECT n FROM Note n " +
           "JOIN n.evaluation e " +
           "WHERE n.eleve.idEleve = :eleveId " +
           "AND e.matiere.id = :matiereId")
    List<Note> findByEleveIdAndMatiereId(@Param("eleveId") Long eleveId,
                                          @Param("matiereId") String matiereId);

    /**
     * Calcule la moyenne d'un élève pour une matière
     * @param eleveId l'identifiant de l'élève
     * @param matiereId l'identifiant de la matière
     * @return la moyenne des notes
     */
    @Query("SELECT AVG(n.valeur) FROM Note n " +
           "JOIN n.evaluation e " +
           "WHERE n.eleve.idEleve = :eleveId " +
           "AND e.matiere.id = :matiereId")
    Double calculateAverageByEleveAndMatiere(@Param("eleveId") Long eleveId,
                                              @Param("matiereId") String matiereId);

    /**
     * Vérifie si une note existe déjà pour un élève et une évaluation
     * @param eleveId l'identifiant de l'élève
     * @param evaluationId l'identifiant de l'évaluation
     * @return true si la note existe, false sinon
     */
    boolean existsByEleveIdEleveAndEvaluationId(Long eleveId, Long evaluationId);
}

