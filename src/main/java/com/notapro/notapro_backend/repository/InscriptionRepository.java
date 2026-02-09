package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Inscription;
import com.notapro.notapro_backend.enums.StatutInscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des inscriptions
 */
@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    /**
     * Recherche les inscriptions d'un élève
     * @param eleveId l'identifiant de l'élève
     * @return la liste des inscriptions de l'élève
     */
    List<Inscription> findByEleveIdEleve(Long eleveId);

    /**
     * Recherche les inscriptions d'une année scolaire
     * @param anneeId l'identifiant de l'année scolaire
     * @return la liste des inscriptions de l'année
     */
    List<Inscription> findByAnneeScolaireId(Long anneeId);

    /**
     * Vérifie si un élève est déjà inscrit pour une année scolaire
     * @param eleveId l'identifiant de l'élève
     * @param anneeId l'identifiant de l'année scolaire
     * @return l'inscription trouvée ou vide
     */
    Optional<Inscription> findByEleveIdEleveAndAnneeScolaireId(Long eleveId, Long anneeId);

    /**
     * Recherche les inscriptions par statut
     * @param statut le statut de l'inscription
     * @return la liste des inscriptions avec ce statut
     */
    List<Inscription> findByStatut(StatutInscription statut);

    /**
     * Recherche les inscriptions validées d'une année scolaire
     * @param anneeId l'identifiant de l'année scolaire
     * @param statut le statut de l'inscription
     * @return la liste des inscriptions validées
     */
    List<Inscription> findByAnneeScolaireIdAndStatut(Long anneeId, StatutInscription statut);

    /**
     * Vérifie si un élève est déjà inscrit pour une année scolaire
     * @param eleveId l'identifiant de l'élève
     * @param anneeId l'identifiant de l'année scolaire
     * @return true si l'inscription existe, false sinon
     */
    boolean existsByEleveIdEleveAndAnneeScolaireId(Long eleveId, Long anneeId);
}

