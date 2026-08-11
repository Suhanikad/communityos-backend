package com.communityos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "flats")
@Getter
@Setter
public class Flat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String flatNumber;

    private String floor;

    private String block;

    private String type;

    private String ownerName;

    private String status;

    @ManyToOne
    @JoinColumn(name = "society_id")
    private Society society;
}