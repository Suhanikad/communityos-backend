package com.communityos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private LocalDate eventDate;

    @Column(nullable = false)
    private LocalTime eventTime;

    @Column(nullable = false)
    private String venue;

    @Column(nullable = false)
    private String organizer;

    @Column(nullable = false)
    private Integer maxParticipants;

    @Column(nullable = false)
    private Integer registeredCount = 0;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private Long societyId;
}