package com.notapro.notapro_backend.service;

import com.notapro.notapro_backend.entity.DemandeInscription;
import com.notapro.notapro_backend.entity.Eleve;
import com.notapro.notapro_backend.entity.Parent;
import com.notapro.notapro_backend.enums.StatutDemande;
import com.notapro.notapro_backend.repository.DemandeInscriptionRepository;
import com.notapro.notapro_backend.repository.EleveRepository;
import com.notapro.notapro_backend.repository.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Implémentation du service de gestion des demandes d'inscription
 * Gère le workflow complet : soumission -> traitement -> validation/refus
 */
@Service
@RequiredArgsConstructor
@Transactional
public class DemandeInscriptionServiceImpl implements DemandeInscriptionService {

    // Injection des repositories par constructeur (généré par Lombok)
    private final DemandeInscriptionRepository demandeInscriptionRepository;
    private final ParentRepository parentRepository;
    private final EleveRepository eleveRepository;

    /**
     * Soumet une nouvelle demande d'inscription
     * Logique métier :
     * 1. Vérifier que le parent existe (c'est lui qui fait la demande)
     * 2. Associer le parent à la demande
     * 3. Gérer l'élève selon le cas :
     *    - Si idEleve != null (Réinscription) : Récupérer et associer l'élève existant
     *    - Si idEleve == null (Nouvel élève) : Les infos sont dans l'objet demande
     * 4. Initialiser la date et le statut
     * 5. Sauvegarder la demande
     *
     * Cas d'usage : Un parent remplit le formulaire d'inscription pour son enfant
     */
    @Override
    public DemandeInscription soumettreDemande(DemandeInscription demande, Long idParent, Long idEleve) {
        // Étape 1 : Récupérer le parent qui fait la demande
        // On vérifie qu'il existe bien dans le système
        Parent parent = parentRepository.findById(idParent)
                .orElseThrow(() -> new RuntimeException(
                        "Parent non trouvé avec l'ID : " + idParent
                ));

        // Étape 2 : Associer le parent à la demande
        demande.setParent(parent);

        // Étape 3 : Gérer l'élève selon le cas
        if (idEleve != null) {
            // Cas RÉINSCRIPTION : L'élève existe déjà dans le système
            // On le récupère et on l'associe à la demande
            Eleve eleve = eleveRepository.findById(idEleve)
                    .orElseThrow(() -> new RuntimeException(
                            "Élève non trouvé avec l'ID : " + idEleve
                    ));
            demande.setEleve(eleve);
        }
        // Cas NOUVEL ÉLÈVE : idEleve est null
        // Les informations du nouvel élève sont supposées être dans l'objet demande
        // L'élève sera créé lors de la validation de la demande

        // Étape 4 : Forcer les valeurs par défaut
        // La date de demande = maintenant (on ne fait pas confiance au client)
        demande.setDateDemande(LocalDateTime.now());
        // Toute nouvelle demande commence en attente de traitement
        demande.setStatut(StatutDemande.EN_ATTENTE);

        // Étape 5 : Sauvegarder et retourner la demande
        return demandeInscriptionRepository.save(demande);
    }

    /**
     * Liste les demandes filtrées par statut
     * Logique : Simple filtrage par statut
     * Cas d'usage :
     * - L'admin veut voir toutes les demandes "EN_ATTENTE" à traiter
     * - Le parent veut voir ses demandes "VALIDEE" ou "REFUSEE"
     */
    @Override
    @Transactional(readOnly = true)
    public List<DemandeInscription> listerDemandesParStatut(StatutDemande statut) {
        return demandeInscriptionRepository.findByStatut(statut);
    }

    /**
     * Traite une demande d'inscription (validation ou refus)
     * Logique métier :
     * 1. Récupérer la demande existante
     * 2. Mettre à jour le statut
     * 3. Si refus, enregistrer le motif (obligatoire pour justifier la décision)
     * 4. Sauvegarder les modifications
     *
     * Cas d'usage : L'administrateur examine une demande et décide de l'accepter ou la refuser
     */
    @Override
    public DemandeInscription traiterDemande(Long idDemande, StatutDemande nouveauStatut, String motifRefus) {
        // Étape 1 : Récupérer la demande à traiter
        DemandeInscription demande = demandeInscriptionRepository.findById(idDemande)
                .orElseThrow(() -> new RuntimeException(
                        "Demande d'inscription non trouvée avec l'ID : " + idDemande
                ));

        // Étape 2 : Mettre à jour le statut
        // Le statut peut être : EN_COURS_TRAITEMENT, VALIDEE, REFUSEE, ANNULEE
        demande.setStatut(nouveauStatut);

        // Étape 3 : En cas de refus, on doit justifier la décision
        // Le motif sera affiché au parent pour expliquer pourquoi la demande est refusée
        if (nouveauStatut == StatutDemande.REFUSEE) {
            if (motifRefus == null || motifRefus.isBlank()) {
                throw new IllegalArgumentException(
                        "Un motif de refus est obligatoire lors du rejet d'une demande"
                );
            }
            demande.setMotifRefus(motifRefus);
        }

        // Étape 4 : Sauvegarder les modifications
        return demandeInscriptionRepository.save(demande);
    }
}

