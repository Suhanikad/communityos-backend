package com.communityos.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "complaints")
@Data
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String category;

    private String priority;

    private String status;

    private Long residentId;

    private Long flatId;

    private Long societyId;
}