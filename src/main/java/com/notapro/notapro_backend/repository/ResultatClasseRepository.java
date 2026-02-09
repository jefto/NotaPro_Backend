package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.ResultatClasse;
import com.notapro.notapro_backend.enums.TypeDecision;
import com.notapro.notapro_backend.enums.TypeMention;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des résultats de classe
 */
@Repository
public interface ResultatClasseRepository extends JpaRepository<ResultatClasse, Long> {

    /**
     * Recherche les résultats d'une inscription
     * @param inscriptionId l'identifiant de l'inscription
     * @return la liste des résultats de l'inscription
     */
    List<ResultatClasse> findByInscriptionId(Long inscriptionId);

    /**
     * Recherche les résultats d'une période
     * @param periodeId l'identifiant de la période
     * @return la liste des résultats de la période
     */
    List<ResultatClasse> findByPeriodeId(Long periodeId);

    /**
     * Recherche un résultat spécifique
     * @param inscriptionId l'identifiant de l'inscription
     * @param periodeId l'identifiant de la période
     * @return le résultat trouvé ou vide
     */
    Optional<ResultatClasse> findByInscriptionIdAndPeriodeId(Long inscriptionId, Long periodeId);

    /**
     * Recherche les résultats par décision
     * @param decision la décision (ADMIS, AJOURNEE)
     * @return la liste des résultats avec cette décision
     */
    List<ResultatClasse> findByDecision(TypeDecision decision);

    /**
     * Recherche les résultats par mention
     * @param mention la mention recherchée
     * @return la liste des résultats avec cette mention
     */
    List<ResultatClasse> findByMention(TypeMention mention);

    /**
     * Recherche les résultats d'une période par décision
     * @param periodeId l'identifiant de la période
     * @param decision la décision
     * @return la liste des résultats correspondants
     */
    List<ResultatClasse> findByPeriodeIdAndDecision(Long periodeId, TypeDecision decision);
}

