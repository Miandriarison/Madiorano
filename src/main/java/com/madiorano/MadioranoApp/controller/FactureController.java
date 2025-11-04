package com.madiorano.MadioranoApp.controller;

import com.madiorano.MadioranoApp.model.Facture;
import com.madiorano.MadioranoApp.service.FactureService;
import com.madiorano.MadioranoApp.service.TarifService;
import com.madiorano.MadioranoApp.service.AbonneService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/factures")
public class FactureController {

    private final FactureService factureService;
    private final AbonneService abonneService;
    private final TarifService tarifService;

    private static final int PAGE_SIZE = 10;

    public FactureController(FactureService factureService, AbonneService abonneService, TarifService tarifService) {
        this.factureService = factureService;
        this.abonneService = abonneService;
        this.tarifService = tarifService;
    }

    @GetMapping
    public String listFactures(
            Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String mois,
            @RequestParam(required = false) String statut) {

        Pageable pageable = PageRequest.of(page, PAGE_SIZE, Sort.by(Sort.Direction.DESC, "id"));
        Page<Facture> facturesPage;

        if (mois != null && !mois.isEmpty() && statut != null && !statut.isEmpty()) {
            facturesPage = factureService.findByMoisAndStatut(mois, statut, pageable);
        } else if (mois != null && !mois.isEmpty()) {
            facturesPage = factureService.findByMois(mois, pageable);
        } else if (statut != null && !statut.isEmpty()) {
            facturesPage = factureService.findByStatut(statut, pageable);
        } else {
            facturesPage = factureService.getAll(pageable);
        }

        model.addAttribute("abonnes", abonneService.getAll());
        model.addAttribute("facturesPage", facturesPage);
        model.addAttribute("facture", new Facture());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", facturesPage.getTotalPages());
        model.addAttribute("tarifActuel", tarifService.getTarifActuel().getPrixMetreCube());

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
