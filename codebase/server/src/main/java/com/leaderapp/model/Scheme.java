package com.leaderapp.model;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Data
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long leaderId;
    private String title;
    private String status; // PLANNED, ACTIVE, COMPLETED

    @Column(length = 1024)
    private String kpis;

    private LocalDate startDate;
    private LocalDate endDate;

    @Column(length = 1024)
    private String description;

    private String coverImageUrl;

}
