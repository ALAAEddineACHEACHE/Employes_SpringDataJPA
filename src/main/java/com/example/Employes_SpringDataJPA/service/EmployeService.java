package com.example.Employes_SpringDataJPA.service;

import com.example.Employes_SpringDataJPA.entity.Employe;
import org.springframework.data.domain.Page;

import java.util.List;


public interface EmployeService {
    List<Employe> getAll();
    Employe getById(Long id);
    Employe save(Employe employe);
    Employe update(Long id, Employe employe);
    void delete(Long id);
    Page<Employe> getPaginated(int page, int size);
    Page<Employe> getPaginatedSorted(int page, int size, String sortBy);

}
