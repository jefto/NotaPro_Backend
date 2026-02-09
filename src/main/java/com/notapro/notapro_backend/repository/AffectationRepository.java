package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Affectation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion des affectations (enseignant-matière-classe-période)
 */
@Repository
public interface AffectationRepository extends JpaRepository<Affectation, Long> {

    /**
     * Recherche les affectations d'une classe (voir les profs d'une classe)
     * @param classeId l'identifiant de la classe
     * @return la liste des affectations de la classe
     */
    List<Affectation> findByClasseId(Long classeId);

    /**
     * Recherche les affectations d'un enseignant (voir les classes d'un prof)
     * @param enseignantId l'identifiant de l'enseignant
     * @return la liste des affectations de l'enseignant
     */
    List<Affectation> findByEnseignantId(Long enseignantId);

    /**
     * Recherche les affectations d'une matière
     * @param matiereId l'identifiant de la matière
     * @return la liste des affectations de la matière
     */
    List<Affectation> findByMatiereId(String matiereId);

    /**
     * Recherche les affectations d'une période
     * @param periodeId l'identifiant de la période
     * @return la liste des affectations de la période
     */
    List<Affectation> findByPeriodeId(Long periodeId);

    /**
     * Recherche les affectations d'un enseignant pour une classe spécifique
     * @param enseignantId l'identifiant de l'enseignant
     * @param classeId l'identifiant de la classe
     * @return la liste des affectations correspondantes
     */
    List<Affectation> findByEnseignantIdAndClasseId(Long enseignantId, Long classeId);

    /**
     * Recherche les affectations d'une classe pour une matière spécifique
     * @param classeId l'identifiant de la classe
     * @param matiereId l'identifiant de la matière
     * @return la liste des affectations correspondantes
     */
    List<Affectation> findByClasseIdAndMatiereId(Long classeId, String matiereId);
}

