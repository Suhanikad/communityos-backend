package com.communityos.dto;

import lombok.Data;

@Data
public class MaintenanceRequestDTO {

    private String month;

    private Double amount;

    private String dueDate;

    private String paymentDate;

    private String paymentStatus;

    private Long residentId;

    private Long flatId;

    private Long societyId;
}