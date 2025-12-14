package com.leaderapp.controller;

import com.leaderapp.model.Message;
import com.leaderapp.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@Slf4j
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) { this.service = service; }

    @GetMapping
    public List<Message> all(){
        log.debug("Fetching all messages");
        return service.all();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Message> getById(@PathVariable Long id){
        log.debug("get message id={}", id);
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Message> create(@RequestBody Message m){
        log.info("Creating message for leaderId={}", m.getLeaderId());
        Message saved = service.save(m);
        log.info("Created message id={}", saved.getId());
        return ResponseEntity.created(URI.create("/api/messages/"+saved.getId())).body(saved);
    }

    @GetMapping("/leader/{leaderId}")
    public List<Message> byLeader(@PathVariable Long leaderId){
        log.debug("messages by leaderId={}", leaderId);
        return service.findByLeaderId(leaderId);
    }

    @GetMapping("/status/{status}")
    public List<Message> byStatus(@PathVariable String status){
        log.debug("messages by status={}", status);
        return service.findByStatus(status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        log.info("Deleting message id={}", id);
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
