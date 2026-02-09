package com.notapro.notapro_backend.entity;

import com.notapro.notapro_backend.enums.TypeDecision;
import com.notapro.notapro_backend.enums.TypeMention;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité représentant le résultat global d'un élève pour une classe sur une période
 */
@Entity
@Table(name = "resultats_classe")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultatClasse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long moyenne;

    @Column
    private int deliberation;

    @Enumerated(EnumType.STRING)
    @Column(name = "mention", length = 20)
    private TypeMention mention;

    @Enumerated(EnumType.STRING)
    @Column(name = "decision", length = 20)
    private TypeDecision decision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "periode_id", nullable = false)
    private Periode periode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inscription_id", nullable = false)
    private Inscription inscription;
}

