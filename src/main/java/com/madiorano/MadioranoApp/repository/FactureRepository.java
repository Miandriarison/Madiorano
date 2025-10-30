package com.madiorano.MadioranoApp.repository;

import com.madiorano.MadioranoApp.model.Facture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FactureRepository extends JpaRepository<Facture, Long> {
}
