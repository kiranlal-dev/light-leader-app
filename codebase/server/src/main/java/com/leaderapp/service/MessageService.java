package com.leaderapp.service;

import com.leaderapp.model.Message;
import com.leaderapp.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public List<Message> all(){ return repository.findAll(); }
    public Optional<Message> findById(Long id){ return repository.findById(id); }
    public Message save(Message m){ return repository.save(m); }
    public void delete(Long id){ repository.deleteById(id); }
    public List<Message> findByLeaderId(Long leaderId){ return repository.findByLeaderId(leaderId); }
    public List<Message> findByStatus(String status){ return repository.findByStatus(status); }
}
