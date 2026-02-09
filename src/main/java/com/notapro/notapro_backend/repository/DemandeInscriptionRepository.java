package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.DemandeInscription;
import com.notapro.notapro_backend.enums.StatutDemande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour la gestion des demandes d'inscription
 */
@Repository
public interface DemandeInscriptionRepository extends JpaRepository<DemandeInscription, Long> {

    /**
     * Recherche les demandes par statut (pour l'admin : voir les demandes en attente)
     * @param statut le statut de la demande
     * @return la liste des demandes avec ce statut
     */
    List<DemandeInscription> findByStatut(StatutDemande statut);

    /**
     * Recherche les demandes d'un parent
     * @param parentId l'identifiant du parent
     * @return la liste des demandes du parent
     */
    List<DemandeInscription> findByParentId(Long parentId);

    /**
     * Recherche les demandes d'un élève
     * @param eleveId l'identifiant de l'élève
     * @return la liste des demandes de l'élève
     */
    List<DemandeInscription> findByEleveIdEleve(Long eleveId);

    /**
     * Recherche les demandes d'un parent avec un statut spécifique
     * @param parentId l'identifiant du parent
     * @param statut le statut de la demande
     * @return la liste des demandes correspondantes
     */
    List<DemandeInscription> findByParentIdAndStatut(Long parentId, StatutDemande statut);

    /**
     * Compte le nombre de demandes en attente
     * @param statut le statut à compter
     * @return le nombre de demandes
     */
    long countByStatut(StatutDemande statut);
}

