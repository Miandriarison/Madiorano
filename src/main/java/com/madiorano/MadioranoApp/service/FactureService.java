package com.madiorano.MadioranoApp.service;

import com.madiorano.MadioranoApp.model.Facture;
import com.madiorano.MadioranoApp.repository.FactureRepository;

import java.time.LocalDate;
import java.time.YearMonth;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class FactureService {

    private final FactureRepository factureRepository;
    private final TarifService tarifService;

    public FactureService(FactureRepository factureRepository, TarifService tarifService) {
        this.factureRepository = factureRepository;
        this.tarifService = tarifService;
    }

    public Page<Facture> getAll(Pageable pageable) {
        return factureRepository.findAll(pageable);
    }

    public Facture save(Facture facture) {
        // 💧 Récupère le tarif actuel depuis la base
        double prixParM3 = tarifService.getTarifActuel().getPrixMetreCube();

        // ⚙️ Calcule le montant
        facture.setMontant(facture.getConsommation() * prixParM3);

        return factureRepository.save(facture);
    }

    public void delete(Long id) {
        factureRepository.deleteById(id);
    }

    public Facture findById(Long id) {
        return factureRepository.findById(id).orElse(null);
    }

    public Page<Facture> findByStatut(String statut, Pageable pageable) {
        return factureRepository.findByStatutPaiement(statut, pageable);
    }

    public Page<Facture> findByMois(String mois, Pageable pageable) {
        try {
            YearMonth ym = YearMonth.parse(mois); // "2024-10"
            LocalDate start = ym.atDay(1);
            LocalDate end = ym.atEndOfMonth();
            return factureRepository.findByMoisFactureBetween(start, end, pageable);
        } catch (Exception e) {
            // En cas d'erreur de parsing, retourner toutes les factures
            return factureRepository.findAll(pageable);
        }
    }

    public Page<Facture> findByMoisAndStatut(String mois, String statut, Pageable pageable) {
        try {
            YearMonth ym = YearMonth.parse(mois);
            LocalDate start = ym.atDay(1);
            LocalDate end = ym.atEndOfMonth();
            return factureRepository.findByMoisFactureBetweenAndStatutPaiement(start, end, statut, pageable);
        } catch (Exception e) {
            // En cas d'erreur, retourner les factures filtrées seulement par statut
            return factureRepository.findByStatutPaiement(statut, pageable);
        }
    }

}
