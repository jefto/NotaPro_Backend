package com.notapro.notapro_backend.entity;

import com.notapro.notapro_backend.enums.StatutInscription;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité représentant une inscription d'un élève pour une année scolaire
 */
@Entity
@Table(name = "inscriptions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_inscription")
    private LocalDateTime dateInscription;

    @Column(name = "montant_total", precision = 10, scale = 2)
    private BigDecimal montantTotal;

    @Column(name = "montant_verse", precision = 10, scale = 2)
    private BigDecimal montantVerse;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "motif_refus", length = 500)
    private String motifRefus;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 20)
    private StatutInscription statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "annee_scolaire_id", nullable = false)
    private AnneeScolaire anneeScolaire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id", nullable = false)
    private Eleve eleve;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demande_inscription_id")
    private DemandeInscription demandeInscription;

    @OneToMany(mappedBy = "inscription", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ResultatMatiere> resultatsMatiere = new ArrayList<>();

    @OneToMany(mappedBy = "inscription", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ResultatClasse> resultatsClasse = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        if (this.dateInscription == null) {
            this.dateInscription = LocalDateTime.now();
        }
        if (this.statut == null) {
            this.statut = StatutInscription.EN_ATTENTE;
        }
    }
}

