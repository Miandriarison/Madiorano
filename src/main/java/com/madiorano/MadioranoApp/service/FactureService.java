package com.madiorano.MadioranoApp.service;

import com.madiorano.MadioranoApp.model.Facture;
import com.madiorano.MadioranoApp.repository.FactureRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class FactureService {

    private final FactureRepository factureRepository;

    public FactureService(FactureRepository factureRepository) {
        this.factureRepository = factureRepository;
    }

    public Page<Facture> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return factureRepository.findAll(pageable);
    }

    public Facture save(Facture facture) {
        facture.calculerMontant();
        return factureRepository.save(facture);
    }

    public void delete(Long id) {
        factureRepository.deleteById(id);
    }

    public Facture findById(Long id) {
        return factureRepository.findById(id).orElse(null);
    }
}
