package com.leaderapp.model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
public class LeaderProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 2048)
    private String bio;

    private String role;
    private String areaOfWork;

    @Column(length = 1024)
    private String themeConfig; // JSON string for theme config

    private LocalDateTime createdAt = LocalDateTime.now();

}
