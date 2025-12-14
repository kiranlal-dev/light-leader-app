package com.leaderapp.service;

import com.leaderapp.model.Scheme;
import com.leaderapp.repository.SchemeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchemeService {
    private final SchemeRepository repository;

    public SchemeService(SchemeRepository repository) {
        this.repository = repository;
    }

    public List<Scheme> all() { return repository.findAll(); }

    public Optional<Scheme> findById(Long id) { return repository.findById(id); }

    public Scheme save(Scheme s) { return repository.save(s); }

    public void delete(Long id) { repository.deleteById(id); }

    public List<Scheme> findByLeaderId(Long leaderId) { return repository.findByLeaderId(leaderId); }
}
