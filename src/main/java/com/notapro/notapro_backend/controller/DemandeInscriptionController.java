package com.notapro.notapro_backend.controller;

import com.notapro.notapro_backend.entity.DemandeInscription;
import com.notapro.notapro_backend.enums.StatutDemande;
import com.notapro.notapro_backend.service.DemandeInscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des demandes d'inscription
 * Expose les endpoints pour soumettre, lister et traiter les demandes
 */
@RestController
@RequestMapping("/api/demandes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DemandeInscriptionController {

    private final DemandeInscriptionService demandeInscriptionService;

    /**
     * POST /api/demandes/soumettre
     * Soumet une nouvelle demande d'inscription
     *
     * @param demande la demande à soumettre (JSON)
     * @param idParent l'identifiant du parent qui fait la demande
     * @param idEleve l'identifiant de l'élève (optionnel, null si nouvel élève)
     * @return la demande créée avec statut 201 CREATED
     *         ou erreur 400 si parent/élève non trouvé
     */
    @PostMapping("/soumettre")
    public ResponseEntity<?> soumettreDemande(
            @RequestBody DemandeInscription demande,
            @RequestParam Long idParent,
            @RequestParam(required = false) Long idEleve) {
        try {
            DemandeInscription demandeCreee = demandeInscriptionService.soumettreDemande(
                    demande, idParent, idEleve
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(demandeCreee);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/demandes/statut/{statut}
     * Liste les demandes filtrées par statut
     *
     * @param statut le statut recherché (EN_ATTENTE, VALIDEE, REFUSEE, etc.)
     * @return la liste des demandes avec statut 200 OK
     */
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<DemandeInscription>> listerDemandesParStatut(
            @PathVariable StatutDemande statut) {
        List<DemandeInscription> demandes = demandeInscriptionService.listerDemandesParStatut(statut);
        return ResponseEntity.ok(demandes);
    }

    /**
     * PATCH /api/demandes/{id}/traiter
     * Traite une demande (validation ou refus par l'administration)
     *
     * @param id l'identifiant de la demande
     * @param statut le nouveau statut à appliquer
     * @param motif le motif de refus (optionnel, obligatoire si statut = REFUSEE)
     * @return la demande mise à jour avec statut 200 OK
     *         ou erreur 400 si demande non trouvée ou motif manquant
     */
    @PatchMapping("/{id}/traiter")
    public ResponseEntity<?> traiterDemande(
            @PathVariable Long id,
            @RequestParam StatutDemande statut,
            @RequestParam(required = false) String motif) {
        try {
            DemandeInscription demandeMiseAJour = demandeInscriptionService.traiterDemande(
                    id, statut, motif
            );
            return ResponseEntity.ok(demandeMiseAJour);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}


