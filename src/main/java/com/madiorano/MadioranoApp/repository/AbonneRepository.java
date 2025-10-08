package com.madiorano.MadioranoApp.repository;

import com.madiorano.MadioranoApp.model.Abonne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AbonneRepository extends JpaRepository<Abonne, Long> {
}

