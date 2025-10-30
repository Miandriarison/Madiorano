package com.madiorano.MadioranoApp.controller;

import com.madiorano.MadioranoApp.model.Facture;
import com.madiorano.MadioranoApp.service.FactureService;
import com.madiorano.MadioranoApp.service.AbonneService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/factures")
public class FactureController {

    private final FactureService factureService;
    private final AbonneService abonneService;

    private static final int PAGE_SIZE = 10;

    public FactureController(FactureService factureService, AbonneService abonneService) {
        this.factureService = factureService;
        this.abonneService = abonneService;
    }

    @GetMapping
    public String listFactures(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Facture> facturesPage = factureService.getAll(page, PAGE_SIZE);

        // Liste des abonnés complète
        model.addAttribute("abonnes", abonneService.getAll());

        model.addAttribute("facturesPage", facturesPage);
        model.addAttribute("facture", new Facture());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", facturesPage.getTotalPages());
        return "factures";
    }


    @PostMapping("/save")
    public String saveFacture(@ModelAttribute Facture facture) {
        factureService.save(facture);
        return "redirect:/factures";
    }

    @GetMapping("/delete/{id}")
    public String deleteFacture(@PathVariable Long id) {
        factureService.delete(id);
        return "redirect:/factures";
    }

    @GetMapping("/payer/{id}")
    public String payerFacture(@PathVariable Long id) {
        Facture facture = factureService.findById(id);
        if (facture != null) {
            facture.setStatutPaiement("Payé");
            factureService.save(facture);
        }
        return "redirect:/factures";
    }
}
