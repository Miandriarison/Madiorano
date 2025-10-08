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

    public List<Abonne> getAll() {
        return abonneRepository.findAll();
    }

    public Abonne save(Abonne abonne) {
        return abonneRepository.save(abonne);
    }

    public void delete(Long id) {
        abonneRepository.deleteById(id);
    }

    public Abonne findById(Long id) {
        return abonneRepository.findById(id).orElse(null);
    }
    public Page<Abonne> getAll(Pageable pageable) {
    return abonneRepository.findAll(pageable);
}
}
