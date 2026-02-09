package com.notapro.notapro_backend.entity;

import com.notapro.notapro_backend.enums.TypePeriode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une période scolaire (trimestre ou semestre)
 */
@Entity
@Table(name = "periodes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Periode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String libelle;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", length = 20)
    private TypePeriode type;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @OneToMany(mappedBy = "periode", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Affectation> affectations = new ArrayList<>();

    @OneToMany(mappedBy = "periode", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ResultatMatiere> resultatsMatiere = new ArrayList<>();

    @OneToMany(mappedBy = "periode", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ResultatClasse> resultatsClasse = new ArrayList<>();
}

