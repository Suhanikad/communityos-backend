package com.communityos.dto;

import lombok.Data;

@Data
public class ComplaintRequestDTO {

    private String title;

    private String description;

    private String category;

    private String priority;

    private String status;

    private Long residentId;

    private Long flatId;

    private Long societyId;
}