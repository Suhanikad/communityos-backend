package com.communityos.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NoticeResponseDTO {

    private Long id;

    private String title;

    private String description;

    private String publishDate;

    private String expiryDate;

    private String createdBy;

    private Long societyId;
}