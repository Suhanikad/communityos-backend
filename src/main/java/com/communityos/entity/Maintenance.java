package com.communityos.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "maintenance")
@Data
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String month;

    private Double amount;

    private String dueDate;

    private String paymentDate;

    private String paymentStatus;

    private Long residentId;

    private Long flatId;

    private Long societyId;
}