package com.madiorano.MadioranoApp.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "abonne_id")
    private Abonne abonne;

    private LocalDate moisFacture;

    private double consommation; // en m³

    private double montant; // calculé automatiquement

    private String statutPaiement; // "Payé" ou "Non payé"

    public Facture() {}

    // ⚙️ Calcul automatique du montant
    public void calculerMontant() {
        double prixParM3 = 1500; // tarif fixe pour le moment
        this.montant = consommation * prixParM3;
    }

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Abonne getAbonne() { return abonne; }
    public void setAbonne(Abonne abonne) { this.abonne = abonne; }

    public LocalDate getMoisFacture() { return moisFacture; }
    public void setMoisFacture(LocalDate moisFacture) { this.moisFacture = moisFacture; }

    public double getConsommation() { return consommation; }
    public void setConsommation(double consommation) { this.consommation = consommation; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(String statutPaiement) { this.statutPaiement = statutPaiement; }
}
