package com.communityos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VisitorResponseDTO {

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