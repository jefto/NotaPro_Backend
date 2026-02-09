package com.notapro.notapro_backend.controller;

import com.notapro.notapro_backend.entity.Role;
import com.notapro.notapro_backend.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des rôles
 * Expose les endpoints pour créer et lister les rôles
 */
@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RoleController {

    private final RoleService roleService;

    /**
     * POST /api/roles
     * Crée un nouveau rôle dans le système
     *
     * @param role le rôle à créer (JSON)
     * @return le rôle créé avec statut 201 CREATED
     */
    @PostMapping
    public ResponseEntity<?> creerRole(@RequestBody Role role) {
        try {
            Role roleCreer = roleService.creerRole(role);
            return ResponseEntity.status(HttpStatus.CREATED).body(roleCreer);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * GET /api/roles
     * Liste tous les rôles disponibles
     *
     * @return la liste des rôles avec statut 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Role>> listerRoles() {
        List<Role> roles = roleService.listerRoles();
        return ResponseEntity.ok(roles);
    }
}

