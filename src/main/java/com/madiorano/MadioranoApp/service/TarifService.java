package com.madiorano.MadioranoApp.service;

import com.madiorano.MadioranoApp.model.Tarif;
import com.madiorano.MadioranoApp.repository.TarifRepository;
import org.springframework.stereotype.Service;

@Service
public class TarifService {

    private final TarifRepository tarifRepository;

    public TarifService(TarifRepository tarifRepository) {
        this.tarifRepository = tarifRepository;
    }

    // ✅ Récupère le tarif actuel
    public Tarif getTarifActuel() {
        return tarifRepository.findAll().stream().findFirst()
                .orElseGet(() -> tarifRepository.save(new Tarif(1500.0))); // valeur par défaut
    }

    // ✅ Met à jour le tarif
    public void updateTarif(double nouveauTarif) {
        Tarif tarif = getTarifActuel();
        tarif.setPrixMetreCube(nouveauTarif);
        tarifRepository.save(tarif);
    }
}
