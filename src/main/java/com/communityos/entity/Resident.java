package com.communityos.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "residents")
@Data
public class Resident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String phone;

    private String gender;

    private LocalDate dob;

    private String relation;

    private Long flatId;

    private Long societyId;

    private Boolean owner;

    private String status;
}