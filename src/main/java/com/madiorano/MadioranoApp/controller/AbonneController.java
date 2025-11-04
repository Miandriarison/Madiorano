package com.madiorano.MadioranoApp.controller;

import com.madiorano.MadioranoApp.model.Abonne;
import com.madiorano.MadioranoApp.service.AbonneService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/abonnes")
public class AbonneController {

    private final AbonneService abonneService;
    private static final int PAGE_SIZE = 9;

    public AbonneController(AbonneService abonneService) {
        this.abonneService = abonneService;
    }

    @GetMapping
    public String listAbonnes(Model model,
                          @RequestParam(defaultValue = "0") int page,
                          @RequestParam(required = false) String keyword) {
    if (page < 0) page = 0;
        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        Page<Abonne> abonnesPage = abonneService.search(keyword, pageable);

        model.addAttribute("abonnesPage", abonnesPage);
        model.addAttribute("abonne", new Abonne());
        model.addAttribute("keyword", keyword);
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

    // 🔍 Endpoint AJAX de recherche
    @GetMapping("/search")
    @ResponseBody
    public List<Abonne> searchAbonnes(@RequestParam String keyword) {
        return abonneService.search(keyword);
    }

    @GetMapping("/abonnes/search")
    @ResponseBody
    public List<Abonne> search(@RequestParam String keyword) {
        return abonneService.search(keyword);
    }

}
