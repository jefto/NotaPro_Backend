package com.notapro.notapro_backend.entity;

import com.notapro.notapro_backend.enums.StatutDemande;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entité représentant une demande d'inscription d'un élève
 */
@Entity
@Table(name = "demandes_inscription")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DemandeInscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", nullable = false)
    private Parent parent;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "eleve_id", nullable = false)
    private Eleve eleve;

    @Column(name = "classe_demandee", length = 100)
    private String classeDemandee;

    @Column(name = "date_demande")
    private LocalDateTime dateDemande;

    @Column(name = "document_joint")
    private String documentJoint;

    @Column(name = "motif_refus", length = 500)
    private String motifRefus;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", length = 30)
    private StatutDemande statut;

    @OneToOne(mappedBy = "demandeInscription", fetch = FetchType.LAZY)
    private Inscription inscription;

    @PrePersist
    protected void onCreate() {
        if (this.dateDemande == null) {
            this.dateDemande = LocalDateTime.now();
        }
        if (this.statut == null) {
            this.statut = StatutDemande.EN_ATTENTE;
        }
    }
}

