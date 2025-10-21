package com.example.lab5crm.service;

import com.example.lab5crm.model.Operator;
import com.example.lab5crm.repository.OperatorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OperatorService {
    private final OperatorRepository repo;

    public OperatorService(OperatorRepository repo) { this.repo = repo; }

    public List<Operator> findAll() { return repo.findAll(); }
    public Optional<Operator> findById(Long id) { return repo.findById(id); }
    public Operator save(Operator o) { return repo.save(o); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
