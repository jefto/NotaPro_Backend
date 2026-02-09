package com.notapro.notapro_backend.service;

import com.notapro.notapro_backend.entity.DemandeInscription;
import com.notapro.notapro_backend.enums.StatutDemande;

import java.util.List;

/**
 * Interface de service pour la gestion des demandes d'inscription
 */
public interface DemandeInscriptionService {

    /**
     * Soumet une nouvelle demande d'inscription
     * @param demande la demande à soumettre
     * @param idParent l'identifiant du parent qui fait la demande
     * @param idEleve l'identifiant de l'élève concerné
     * @return la demande sauvegardée
     * @throws RuntimeException si le parent ou l'élève n'existe pas
     */
    DemandeInscription soumettreDemande(DemandeInscription demande, Long idParent, Long idEleve);

    /**
     * Liste les demandes filtrées par statut
     * @param statut le statut recherché (EN_ATTENTE, VALIDEE, REFUSEE, etc.)
     * @return liste des demandes correspondantes
     */
    List<DemandeInscription> listerDemandesParStatut(StatutDemande statut);

    /**
     * Traite une demande (validation ou refus par l'administration)
     * @param idDemande l'identifiant de la demande
     * @param nouveauStatut le nouveau statut à appliquer
     * @param motifRefus le motif en cas de refus (peut être null si validée)
     * @return la demande mise à jour
     * @throws RuntimeException si la demande n'existe pas
     */
    DemandeInscription traiterDemande(Long idDemande, StatutDemande nouveauStatut, String motifRefus);
}

