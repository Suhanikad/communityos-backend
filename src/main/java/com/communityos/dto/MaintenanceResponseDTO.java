package com.communityos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MaintenanceResponseDTO {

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