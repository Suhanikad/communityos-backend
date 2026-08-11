package com.communityos.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "notices")
@Data
public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String publishDate;

    private String expiryDate;

    private String createdBy;

    private Long societyId;
}