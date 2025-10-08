package com.madiorano.MadioranoApp.controller;

import com.madiorano.MadioranoApp.model.Abonne;
import com.madiorano.MadioranoApp.service.AbonneService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/abonnes")
public class AbonneController {

    private final AbonneService abonneService;
    private static final int PAGE_SIZE = 10;

    public AbonneController(AbonneService abonneService) {
        this.abonneService = abonneService;
    }

    @GetMapping
    public String listAbonnes(Model model, @RequestParam(defaultValue = "0") int page) {
        if (page < 0) page = 0;
        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        Page<Abonne> abonnesPage = abonneService.getAll(pageable);

        model.addAttribute("abonnesPage", abonnesPage);
        model.addAttribute("abonne", new Abonne());
        return "abonnes";
    }

    @PostMapping("/save")
    public String saveAbonne(@ModelAttribute Abonne abonne) {
        abonneService.save(abonne);
        return "redirect:/abonnes";
    }

    @GetMapping("/delete/{id}")
    public String deleteAbonne(@PathVariable Long id) {
        abonneService.delete(id);
        return "redirect:/abonnes";
    }

    /*
     * Remarque :
     * - Le mapping /edit/{id} existait dans ta version. Ici on le laisse optionnel.
     * - L'édition principale se fait côté client (modal) : le bouton "Modifier" ouvre le modal et envoie au POST /abonnes/save.
     */
    // @GetMapping("/edit/{id}")
    // public String editAbonne(@PathVariable Long id, Model model) {
    //     Abonne abonne = abonneService.findById(id);
    //     model.addAttribute("abonne", abonne);
    //     model.addAttribute("abonnesPage", abonneService.getAll(PageRequest.of(0, 5)));
    //     return "abonnes";
    // }
}
