package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.ResultatMatiere;
import com.notapro.notapro_backend.enums.TypeMention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des résultats par matière
 */
@Repository
public interface ResultatMatiereRepository extends JpaRepository<ResultatMatiere, Long> {

    /**
     * Recherche les résultats d'une inscription
     * @param inscriptionId l'identifiant de l'inscription
     * @return la liste des résultats de l'inscription
     */
    List<ResultatMatiere> findByInscriptionId(Long inscriptionId);

    /**
     * Recherche les résultats d'une période
     * @param periodeId l'identifiant de la période
     * @return la liste des résultats de la période
     */
    List<ResultatMatiere> findByPeriodeId(Long periodeId);

    /**
     * Recherche les résultats d'une matière
     * @param matiereId l'identifiant de la matière
     * @return la liste des résultats de la matière
     */
    List<ResultatMatiere> findByMatiereId(String matiereId);

    /**
     * Recherche un résultat spécifique
     * @param inscriptionId l'identifiant de l'inscription
     * @param matiereId l'identifiant de la matière
     * @param periodeId l'identifiant de la période
     * @return le résultat trouvé ou vide
     */
    Optional<ResultatMatiere> findByInscriptionIdAndMatiereIdAndPeriodeId(
            Long inscriptionId, String matiereId, Long periodeId);

    /**
     * Recherche les résultats par mention
     * @param mention la mention recherchée
     * @return la liste des résultats avec cette mention
     */
    List<ResultatMatiere> findByMention(TypeMention mention);
}

