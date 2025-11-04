package com.madiorano.MadioranoApp.model;

import jakarta.persistence.*;

@Entity
public class Tarif {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double prixMetreCube; // 💧 prix actuel du m³

    public Tarif() {}

    public Tarif(double prixMetreCube) {
        this.prixMetreCube = prixMetreCube;
    }

    public Long getId() {
        return id;
    }

    public double getPrixMetreCube() {
        return prixMetreCube;
    }

    public void setPrixMetreCube(double prixMetreCube) {
        this.prixMetreCube = prixMetreCube;
    }
}
