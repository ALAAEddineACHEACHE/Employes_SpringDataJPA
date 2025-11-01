package com.example.Employes_SpringDataJPA.controller;

import com.example.Employes_SpringDataJPA.entity.Employe;
import com.example.Employes_SpringDataJPA.service.EmployeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/employes")
public class EmployeMvcController {

    private final EmployeService service;

    // 🏠 Liste des employés
    @GetMapping
    public String list(Model model) {
        model.addAttribute("employes", service.getAll());
        return "listEmploye";
    }

    // ➕ Formulaire d’ajout
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("employe", new Employe());
        return "addEmploye";
    }

    // ✅ Soumission d’un employé
    @PostMapping("/save")
    public String save(@ModelAttribute Employe employe) {
        service.save(employe);
        return "redirect:/employes";
    }

    // ✏️ Formulaire de modification
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Employe emp = service.getById(id);
        model.addAttribute("employe", emp);
        return "updateEmploye";
    }

    // ✅ Soumission de la mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Employe employe) {
        service.update(id, employe);
        return "redirect:/employes";
    }

    // ❌ Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/employes";
    }
}
