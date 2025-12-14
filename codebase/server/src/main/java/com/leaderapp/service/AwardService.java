package com.leaderapp.service;

import com.leaderapp.model.Award;
import com.leaderapp.repository.AwardRepository;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class AwardService {
    private final AwardRepository repository;

    public AwardService(AwardRepository repository) {
        this.repository = repository;
    }

    public List<Award> all() { return repository.findAll(); }

    public Optional<Award> findById(Long id) { return repository.findById(id); }

    public Award save(Award a) {
        log.debug("Saving award for leaderId={} title={}", a.getLeaderId(), a.getTitle());
        Award s = repository.save(a);
        log.debug("Saved award id={}", s.getId());
        return s;
    }

    public void delete(Long id) {
        log.debug("Deleting award id={}", id);
        repository.deleteById(id);
    }

    public List<Award> findByLeaderId(Long leaderId) { return repository.findByLeaderId(leaderId); }
}
