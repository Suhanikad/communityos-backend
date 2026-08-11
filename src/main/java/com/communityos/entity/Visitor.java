package com.communityos.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "visitors")
@Data
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitorName;

    private String phone;

    private String purpose;

    private String vehicleNumber;

    private String checkInTime;

    private String checkOutTime;

    private String status;

    private Long residentId;

    private Long flatId;

    private Long societyId;
}