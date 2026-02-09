package com.notapro.notapro_backend.entity;

import com.notapro.notapro_backend.enums.TypeMention;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité représentant le résultat d'un élève pour une matière sur une période
 */
@Entity
@Table(name = "resultats_matiere")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultatMatiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long moyenne;

    @Enumerated(EnumType.STRING)
    @Column(name = "mention", length = 20)
    private TypeMention mention;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matiere_id", nullable = false)
    private Matiere matiere;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "periode_id", nullable = false)
    private Periode periode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inscription_id", nullable = false)
    private Inscription inscription;
}

