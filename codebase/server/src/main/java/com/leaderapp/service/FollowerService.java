package com.leaderapp.service;

import com.leaderapp.model.Follower;
import com.leaderapp.repository.FollowerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FollowerService {
    private final FollowerRepository repository;

    public FollowerService(FollowerRepository repository) {
        this.repository = repository;
    }

    public List<Follower> all(){ return repository.findAll(); }
    public Optional<Follower> findById(Long id){ return repository.findById(id); }
    public Follower save(Follower f){ return repository.save(f); }
    public void delete(Long id){ repository.deleteById(id); }
    public List<Follower> findByLeaderId(Long leaderId){ return repository.findByLeaderId(leaderId); }
}
