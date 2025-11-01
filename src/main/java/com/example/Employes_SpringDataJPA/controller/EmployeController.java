package com.example.Employes_SpringDataJPA.controller;

import com.example.Employes_SpringDataJPA.entity.Employe;
import com.example.Employes_SpringDataJPA.service.EmployeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/rest")
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeService service;

    // Ajouter un employé
    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody Employe e) {
        Employe saved = service.save(e);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Employé ajouté avec succès");
        response.put("employe", saved);
        return ResponseEntity.ok(response);
    }

    // Récupérer tous les employés
    @GetMapping("/all")
    public List<Employe> getAll() {
        return service.getAll();
    }

    //  Récupérer par ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Employe emp = service.getById(id);
        if (emp == null) {
            return ResponseEntity.status(404).body(Map.of("message", "Employé introuvable"));
        }
        return ResponseEntity.ok(emp);
    }

    //  Supprimer
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        Employe emp = service.getById(id);
        if (emp == null) {
            return ResponseEntity.status(404).body(Map.of("message", "Aucun employé trouvé avec cet ID"));
        }
        service.delete(id);
        return ResponseEntity.ok(Map.of("message", "Employé supprimé avec succès ✅"));
    }

    // 🔄 Mettre à jour
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Employe e) {
        try {
            Employe updated = service.update(id, e);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Employé mis à jour avec succès ✅");
            response.put("employe", updated);
            return ResponseEntity.ok(response);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(Map.of("message", "Employé non trouvé"));
        }
    }

    // 📄 Pagination
    @GetMapping("/pagination/{page}/{size}")
    public Page<Employe> getPaginated(@PathVariable int page, @PathVariable int size) {
        return service.getPaginated(page, size);
    }

    // 📊 Pagination triée par nom ou salaire
    @GetMapping("/pagination/sorted")
    public Page<Employe> getPaginatedSorted(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy // "nom" ou "salaire"
    ) {
        return service.getPaginatedSorted(page, size, sortBy);
    }
}
