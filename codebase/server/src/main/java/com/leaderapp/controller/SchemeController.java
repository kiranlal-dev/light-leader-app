package com.leaderapp.controller;

import com.leaderapp.model.Scheme;
import com.leaderapp.service.SchemeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/schemes")
public class SchemeController {

    private final SchemeService service;

    public SchemeController(SchemeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Scheme> all() { return service.all(); }

    @GetMapping("/{id}")
    public ResponseEntity<Scheme> getById(@PathVariable Long id){ return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PostMapping
    public ResponseEntity<Scheme> create(@RequestBody Scheme s){ Scheme saved = service.save(s); return ResponseEntity.created(URI.create("/api/schemes/"+saved.getId())).body(saved); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/leader/{leaderId}")
    public List<Scheme> byLeader(@PathVariable Long leaderId){ return service.findByLeaderId(leaderId); }
}
