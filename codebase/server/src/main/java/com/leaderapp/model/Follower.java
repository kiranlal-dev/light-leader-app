package com.leaderapp.model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
public class Follower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long leaderId;
    private String userId; // can be email or external id
    private String locale;
    private LocalDateTime joinedAt = LocalDateTime.now();

    @Column(length = 1024)
    private String notificationPrefs;
}
