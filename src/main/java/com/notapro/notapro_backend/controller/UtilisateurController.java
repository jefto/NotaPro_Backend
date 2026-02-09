package com.notapro.notapro_backend.controller;

import com.notapro.notapro_backend.entity.Utilisateur;
import com.notapro.notapro_backend.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des utilisateurs
 * Expose les endpoints pour créer et rechercher des utilisateurs
 */
@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    /**
     * POST /api/utilisateurs
     * Crée un nouvel utilisateur dans le système
     *
     * @param utilisateur l'utilisateur à créer (JSON)
     * @return l'utilisateur créé avec statut 201 CREATED
     *         ou erreur 400 si l'email existe déjà
     */
    @PostMapping
    public ResponseEntity<?> creerUtilisateur(@RequestBody Utilisateur utilisateur) {
        try {
            Utilisateur utilisateurCree = utilisateurService.creerUtilisateur(utilisateur);
            return ResponseEntity.status(HttpStatus.CREATED).body(utilisateurCree);
        } catch (RuntimeException e) {
            // Cas : email déjà utilisé ou autre erreur
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/utilisateurs/email/{email}
     * Recherche un utilisateur par son email
     *
     * @param email l'email de l'utilisateur
     * @return l'utilisateur trouvé avec statut 200 OK
     *         ou erreur 400 si non trouvé
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<?> trouverParEmail(@PathVariable String email) {
        try {
            Utilisateur utilisateur = utilisateurService.trouverParEmail(email);
            return ResponseEntity.ok(utilisateur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/utilisateurs/{id}
     * Recherche un utilisateur par son identifiant
     *
     * @param id l'identifiant de l'utilisateur
     * @return l'utilisateur trouvé avec statut 200 OK
     *         ou erreur 400 si non trouvé
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> trouverParId(@PathVariable Long id) {
        try {
            Utilisateur utilisateur = utilisateurService.trouverParId(id);
            return ResponseEntity.ok(utilisateur);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping // Cette annotation active le GET sur /api/utilisateurs
    public ResponseEntity<List<Utilisateur>> listerUtilisateurs() {
        return ResponseEntity.ok(utilisateurService.listerTous());
    }
}

