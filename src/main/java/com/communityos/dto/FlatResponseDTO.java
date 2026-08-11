package com.communityos.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FlatResponseDTO {

    private Long id;
    private String flatNumber;
    private String floor;
    private String block;
    private String type;
    private String ownerName;
    private String status;

    private String societyName;
}