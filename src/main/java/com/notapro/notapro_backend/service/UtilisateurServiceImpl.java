package com.notapro.notapro_backend.service;

import com.notapro.notapro_backend.entity.Utilisateur;
import com.notapro.notapro_backend.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du service de gestion des utilisateurs
 */
@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurServiceImpl implements UtilisateurService {

    // Injection du repository par constructeur (généré par Lombok)
    private final UtilisateurRepository utilisateurRepository;

    /**
     * Crée un nouvel utilisateur dans le système
     * Logique métier :
     * 1. Vérification de l'unicité de l'email (un email = un compte)
     * 2. Encodage du mot de passe (sécurité)
     * 3. Sauvegarde en base de données
     */
    @Override
    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        // Étape 1 : Vérifier si l'email est déjà utilisé
        // On ne peut pas avoir deux utilisateurs avec le même email
        if (utilisateurRepository.existsByEmail(utilisateur.getEmail())) {
            throw new RuntimeException("Cet email est déjà utilisé");
        }

        // Étape 2 : Sécuriser le mot de passe avant stockage
        // TODO : Encoder le mot de passe ici avec BCrypt
        // Exemple : utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));

        // Étape 3 : Sauvegarder l'utilisateur en base
        return utilisateurRepository.save(utilisateur);
    }

    /**
     * Recherche un utilisateur par son email
     * Logique : Recherche exacte de l'email, exception si non trouvé
     * Cas d'usage : Authentification (login), vérification d'identité
     */
    @Override
    @Transactional(readOnly = true)
    public Utilisateur trouverParEmail(String email) {
        return utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException(
                        "Aucun utilisateur trouvé avec l'email : " + email
                ));
    }

    /**
     * Recherche un utilisateur par son identifiant
     * Logique : Recherche par clé primaire, exception si non trouvé
     * Cas d'usage : Récupération du profil, mise à jour des informations
     */
    @Override
    @Transactional(readOnly = true)
    public Utilisateur trouverParId(Long id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Aucun utilisateur trouvé avec l'ID : " + id
                ));
    }

    @Override
    public List<Utilisateur> listerTous() {
        return utilisateurRepository.findAll();
    }
}

