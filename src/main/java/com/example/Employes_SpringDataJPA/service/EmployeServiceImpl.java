package com.example.Employes_SpringDataJPA.service;
import com.example.Employes_SpringDataJPA.entity.Employe;
import com.example.Employes_SpringDataJPA.Repositery.EmployeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements EmployeService {

    private final EmployeRepository repository;

    @Override
    public List<Employe> getAll() {
        return repository.findAll();
    }
    @Override
    public Page<Employe> getPaginatedSorted(int page, int size, String sortBy) {
        return repository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }


    @Override
    public Employe getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employé avec ID " + id + " introuvable"));
    }

    @Override
    public Employe save(Employe employe) {
        return repository.save(employe);
    }

    @Override
    public Employe update(Long id, Employe employe) {
        Employe existing = getById(id);
        existing.setNom(employe.getNom());
        existing.setPoste(employe.getPoste());
        existing.setSalaire(employe.getSalaire());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Impossible de supprimer : employé inexistant avec ID " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public Page<Employe> getPaginated(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }
}
