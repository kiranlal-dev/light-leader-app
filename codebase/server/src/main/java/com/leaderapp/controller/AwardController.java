package com.leaderapp.controller;

import com.leaderapp.model.Award;
import com.leaderapp.service.AwardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/awards")
@Slf4j
public class AwardController {

    private final AwardService service;

    public AwardController(AwardService service) { this.service = service; }

    @GetMapping
    public List<Award> all() { return service.all(); }

    @GetMapping("/{id}")
    public ResponseEntity<Award> getById(@PathVariable Long id) {
        log.debug("award.getById id={}", id);
        return service.findById(id).map(a -> {
            log.debug("award found id={}", id);
            return ResponseEntity.ok(a);
        }).orElseGet(() -> {
            log.debug("award not found id={}", id);
            return ResponseEntity.notFound().build();
        });
    }

    @PostMapping
    public ResponseEntity<Award> create(@RequestBody Award a) {
        log.info("Creating award for leaderId={} title={}", a.getLeaderId(), a.getTitle());
        Award saved = service.save(a);
        log.info("Created award id={}", saved.getId());
        return ResponseEntity.created(URI.create("/api/awards/"+saved.getId())).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Deleting award id={}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/leader/{leaderId}")
    public List<Award> byLeader(@PathVariable Long leaderId) {
        log.debug("Fetching awards for leaderId={}", leaderId);
        return service.findByLeaderId(leaderId);
    }
}
