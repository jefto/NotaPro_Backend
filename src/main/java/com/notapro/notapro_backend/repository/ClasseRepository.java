package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des classes
 */
@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {

    /**
     * Recherche une classe par son libellé
     * @param libelle le libellé de la classe
     * @return la classe trouvée ou vide
     */
    Optional<Classe> findByLibelle(String libelle);

    /**
     * Recherche les classes par niveau
     * @param niveau le niveau scolaire
     * @return la liste des classes du niveau
     */
    List<Classe> findByNiveau(String niveau);

    /**
     * Vérifie si un libellé de classe existe déjà
     * @param libelle le libellé à vérifier
     * @return true si le libellé existe, false sinon
     */
    boolean existsByLibelle(String libelle);
}

