package com.leaderapp.service;

import com.leaderapp.model.LeaderProfile;
import com.leaderapp.repository.LeaderProfileRepository;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class LeaderProfileService {
    private final LeaderProfileRepository repository;

    public LeaderProfileService(LeaderProfileRepository repository) {
        this.repository = repository;
    }

    public List<LeaderProfile> all() {
        log.debug("Fetching all leader profiles");
        return repository.findAll();
    }

    public Optional<LeaderProfile> findById(Long id) { return repository.findById(id); }

    public LeaderProfile save(LeaderProfile p) {
        log.debug("Saving leader profile name={}", p.getName());
        LeaderProfile s = repository.save(p);
        log.debug("Saved leader id={}", s.getId());
        return s;
    }

    public void delete(Long id) { repository.deleteById(id); }

    public List<LeaderProfile> searchByName(String name) { return repository.findByNameContainingIgnoreCase(name); }
}
