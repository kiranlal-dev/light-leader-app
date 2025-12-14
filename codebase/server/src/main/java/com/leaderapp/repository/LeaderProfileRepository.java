package com.leaderapp.repository;

import com.leaderapp.model.LeaderProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaderProfileRepository extends JpaRepository<LeaderProfile, Long> {
    List<LeaderProfile> findByNameContainingIgnoreCase(String name);
}
