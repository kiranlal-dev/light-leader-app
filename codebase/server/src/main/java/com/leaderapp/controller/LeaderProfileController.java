package com.leaderapp.controller;

import com.leaderapp.model.LeaderProfile;
import com.leaderapp.service.LeaderProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/leaders")
@Slf4j
public class LeaderProfileController {

    private final LeaderProfileService service;

    public LeaderProfileController(LeaderProfileService service) {
        this.service = service;
    }

    @GetMapping
    public List<LeaderProfile> getAll() { return service.all(); }

    @GetMapping("/{id}")
    public ResponseEntity<LeaderProfile> getById(@PathVariable Long id) {
        log.debug("getById: id={}", id);
        return service.findById(id)
                .map(p -> {
                    log.debug("found leader id={}", id);
                    return ResponseEntity.ok(p);
                })
                .orElseGet(() -> {
                    log.debug("leader not found id={}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    public ResponseEntity<LeaderProfile> create(@RequestBody LeaderProfile profile) {
        log.info("Creating leader: name={}", profile.getName());
        LeaderProfile p = service.save(profile);
        log.info("Created leader id={}", p.getId());
        return ResponseEntity.created(URI.create("/api/leaders/" + p.getId())).body(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeaderProfile> update(@PathVariable Long id, @RequestBody LeaderProfile profile) {
        log.info("Updating leader id={}", id);
        return service.findById(id)
                .map(existing -> {
                    existing.setName(profile.getName());
                    existing.setBio(profile.getBio());
                    existing.setRole(profile.getRole());
                    existing.setAreaOfWork(profile.getAreaOfWork());
                    existing.setThemeConfig(profile.getThemeConfig());
                    LeaderProfile saved = service.save(existing);
                    log.info("Updated leader id={}", saved.getId());
                    return ResponseEntity.ok(saved);
                })
                .orElseGet(() -> {
                    log.warn("Attempted update, leader not found id={}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting leader id={}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<LeaderProfile> search(@RequestParam("q") String q) { return service.searchByName(q); }
}
