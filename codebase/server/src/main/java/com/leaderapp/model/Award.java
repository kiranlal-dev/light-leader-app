package com.leaderapp.model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Data
public class Award {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long leaderId; // reference to LeaderProfile id

    private String title;
    private String category;
    private LocalDate awardDate;

    @Column(length = 1024)
    private String description;

}
