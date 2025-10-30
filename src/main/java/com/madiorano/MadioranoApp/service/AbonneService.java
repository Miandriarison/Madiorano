package com.madiorano.MadioranoApp.service;

import com.madiorano.MadioranoApp.model.Abonne;
import com.madiorano.MadioranoApp.repository.AbonneRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AbonneService {

    private final AbonneRepository abonneRepository;

    public AbonneService(AbonneRepository abonneRepository) {
        this.abonneRepository = abonneRepository;
    }

    // 🔹 Méthode pour récupérer tous les abonnés en liste (sans pagination)
    public List<Abonne> getAll() {
        return abonneRepository.findAll();
    }

    // 🔹 Méthode pour récupérer avec pagination
    public Page<Abonne> getAll(Pageable pageable) {
        return abonneRepository.findAll(pageable);
    }

    // 🔹 Recherche avec pagination
    public Page<Abonne> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return abonneRepository.findAll(pageable);
        }
        return abonneRepository.search(keyword.trim(), pageable);
    }

    // 🔹 Recherche sans pagination
    public List<Abonne> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return abonneRepository.findAll();
        }
        return abonneRepository.search(keyword.trim());
    }

    // 🔹 Sauvegarde d’un abonné
    public Abonne save(Abonne abonne) {
        return abonneRepository.save(abonne);
    }

    // 🔹 Suppression
    public void delete(Long id) {
        abonneRepository.deleteById(id);
    }

    // 🔹 Recherche par ID
    public Abonne findById(Long id) {
        return abonneRepository.findById(id).orElse(null);
    }
}
