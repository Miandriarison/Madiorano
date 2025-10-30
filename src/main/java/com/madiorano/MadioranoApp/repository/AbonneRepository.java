package com.madiorano.MadioranoApp.repository;

import com.madiorano.MadioranoApp.model.Abonne;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AbonneRepository extends JpaRepository<Abonne, Long> {

    @Query("SELECT a FROM Abonne a " +
           "WHERE LOWER(a.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.adresse) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.telephone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Abonne> search(String keyword, Pageable pageable);

    @Query("SELECT a FROM Abonne a " +
           "WHERE LOWER(a.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.adresse) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(a.telephone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Abonne> search(String keyword);
}
