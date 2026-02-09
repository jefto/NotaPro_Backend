package com.notapro.notapro_backend.service;

import com.notapro.notapro_backend.entity.Role;

import java.util.List;

/**
 * Interface de service pour la gestion des rôles
 */
public interface RoleService {

    /**
     * Crée et sauvegarde un nouveau rôle
     * @param role le rôle à créer
     * @return le rôle sauvegardé avec son ID généré
     */
    Role creerRole(Role role);

    /**
     * Recherche un rôle par son libellé
     * @param libelle le libellé du rôle (ex: "ADMIN", "PARENT", "ENSEIGNANT")
     * @return le rôle trouvé
     * @throws RuntimeException si le rôle n'existe pas
     */
    Role trouverParLibelle(String libelle);

    /**
     * Retourne la liste de tous les rôles
     * @return liste des rôles
     */
    List<Role> listerRoles();
}

