package com.leaderapp.controller;

import com.leaderapp.model.Follower;
import com.leaderapp.service.FollowerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/followers")
public class FollowerController {

    private final FollowerService service;

    public FollowerController(FollowerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Follower> all(){ return service.all(); }

    @PostMapping
    public ResponseEntity<Follower> create(@RequestBody Follower f){ Follower saved = service.save(f); return ResponseEntity.created(URI.create("/api/followers/"+saved.getId())).body(saved); }

    @GetMapping("/{id}")
    public ResponseEntity<Follower> getById(@PathVariable Long id){ return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @GetMapping("/leader/{leaderId}")
    public List<Follower> byLeader(@PathVariable Long leaderId){ return service.findByLeaderId(leaderId); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
