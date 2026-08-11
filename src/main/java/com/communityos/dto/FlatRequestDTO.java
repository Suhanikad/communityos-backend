package com.communityos.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FlatRequestDTO {

    private String flatNumber;
    private String floor;
    private String block;
    private String type;
    private String ownerName;
    private String status;

    private Long societyId;
}