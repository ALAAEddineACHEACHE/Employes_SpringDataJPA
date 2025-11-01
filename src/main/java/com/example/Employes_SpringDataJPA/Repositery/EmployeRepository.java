package com.example.Employes_SpringDataJPA.Repositery;

import com.example.Employes_SpringDataJPA.entity.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository extends JpaRepository<Employe, Long> {
}
