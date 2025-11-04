package com.madiorano.MadioranoApp.repository;

import com.madiorano.MadioranoApp.model.Facture;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface FactureRepository extends JpaRepository<Facture, Long> {

    @Query("SELECT f FROM Facture f WHERE f.moisFacture BETWEEN :start AND :end")
    Page<Facture> findByMoisFactureBetween(@Param("start") LocalDate start, @Param("end") LocalDate end, Pageable pageable);

    Page<Facture> findByStatutPaiement(String statutPaiement, Pageable pageable);

    @Query("SELECT f FROM Facture f WHERE f.moisFacture BETWEEN :start AND :end AND f.statutPaiement = :statut")
    Page<Facture> findByMoisFactureBetweenAndStatutPaiement(@Param("start") LocalDate start, @Param("end") LocalDate end, @Param("statut") String statut, Pageable pageable);
}
