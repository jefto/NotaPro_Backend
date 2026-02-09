package com.notapro.notapro_backend.repository;

import com.notapro.notapro_backend.entity.Periode;
import com.notapro.notapro_backend.enums.TypePeriode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des périodes
 */
@Repository
public interface PeriodeRepository extends JpaRepository<Periode, Long> {

    /**
     * Recherche une période par son libellé
     * @param libelle le libellé de la période
     * @return la période trouvée ou vide
     */
    Optional<Periode> findByLibelle(String libelle);

    /**
     * Recherche les périodes par type
     * @param type le type de période (TRIMESTRE ou SEMESTRE)
     * @return la liste des périodes du type spécifié
     */
    List<Periode> findByType(TypePeriode type);

    /**
     * Recherche les périodes ordonnées par date de début
     * @return la liste des périodes triées
     */
    List<Periode> findAllByOrderByDateDebutAsc();

    /**
     * Vérifie si un libellé de période existe déjà
     * @param libelle le libellé à vérifier
     * @return true si le libellé existe, false sinon
     */
    boolean existsByLibelle(String libelle);
}

