package com.leaderapp.repository;

import com.leaderapp.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByLeaderId(Long leaderId);
    List<Message> findByStatus(String status);
}
