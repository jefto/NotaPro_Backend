package com.notapro.notapro_backend.service;

import com.notapro.notapro_backend.entity.Role;
import com.notapro.notapro_backend.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du service de gestion des rôles
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    // Injection du repository par constructeur (généré par Lombok)
    private final RoleRepository roleRepository;

    /**
     * Crée un nouveau rôle dans le système
     * Logique : On sauvegarde directement le rôle en base de données
     */
    @Override
    public Role creerRole(Role role) {
        return roleRepository.save(role);
    }

    /**
     * Recherche un rôle par son libellé
     * Logique : On cherche le rôle et on lance une exception s'il n'existe pas
     * Cas d'usage : Attribution d'un rôle à un utilisateur lors de l'inscription
     */
    @Override
    @Transactional(readOnly = true)
    public Role trouverParLibelle(String libelle) {
        return roleRepository.findByLibelle(libelle)
                .orElseThrow(() -> new RuntimeException(
                        "Le rôle '" + libelle + "' n'existe pas dans le système"
                ));
    }

    /**
     * Liste tous les rôles disponibles
     * Logique : Retourne simplement tous les rôles de la base
     * Cas d'usage : Affichage dans une interface d'administration
     */
    @Override
    @Transactional(readOnly = true)
    public List<Role> listerRoles() {
        return roleRepository.findAll();
    }
}

