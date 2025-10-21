package com.example.lab5crm.service;

import com.example.lab5crm.model.ApplicationRequest;
import com.example.lab5crm.repository.ApplicationRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationRequestService {
    private final ApplicationRequestRepository repo;

    public ApplicationRequestService(ApplicationRequestRepository repo) { this.repo = repo; }

    public List<ApplicationRequest> findAll() { return repo.findAll(); }
    public List<ApplicationRequest> findByHandled(boolean handled) { return repo.findByHandled(handled); }
    public Optional<ApplicationRequest> findById(Long id) { return repo.findById(id); }
    public ApplicationRequest save(ApplicationRequest r) { return repo.save(r); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
