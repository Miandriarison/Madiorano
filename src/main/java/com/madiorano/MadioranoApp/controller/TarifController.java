package com.madiorano.MadioranoApp.controller;

import com.madiorano.MadioranoApp.model.Tarif;
import com.madiorano.MadioranoApp.service.TarifService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tarif")
public class TarifController {

    private final TarifService tarifService;

    public TarifController(TarifService tarifService) {
        this.tarifService = tarifService;
    }

    @GetMapping
    public String viewTarif(Model model) {
        Tarif tarif = tarifService.getTarifActuel();
        model.addAttribute("tarif", tarif);
        return "tarif"; // Page Thymeleaf pour voir/modifier le tarif
    }

    @PostMapping("/update")
    public String updateTarif(@RequestParam double prixMetreCube) {
        tarifService.updateTarif(prixMetreCube);
        return "redirect:/tarif";
    }
}
