package com.notapro.notapro_backend.service;

import com.notapro.notapro_backend.entity.Utilisateur;

import java.util.List;

/**
 * Interface de service pour la gestion des utilisateurs
 */
public interface UtilisateurService {

    /**
     * Crée et sauvegarde un nouvel utilisateur
     * @param utilisateur l'utilisateur à créer
     * @return l'utilisateur sauvegardé avec son ID généré
     * @throws RuntimeException si l'email existe déjà
     */
    Utilisateur creerUtilisateur(Utilisateur utilisateur);

    /**
     * Recherche un utilisateur par son email
     * @param email l'email de l'utilisateur
     * @return l'utilisateur trouvé
     * @throws RuntimeException si l'utilisateur n'existe pas
     */
    Utilisateur trouverParEmail(String email);

    /**
     * Recherche un utilisateur par son identifiant
     * @param id l'identifiant de l'utilisateur
     * @return l'utilisateur trouvé
     * @throws RuntimeException si l'utilisateur n'existe pas
     */
    Utilisateur trouverParId(Long id);

    List<Utilisateur> listerTous();
}

