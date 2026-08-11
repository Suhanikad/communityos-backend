package com.communityos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ComplaintResponseDTO {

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