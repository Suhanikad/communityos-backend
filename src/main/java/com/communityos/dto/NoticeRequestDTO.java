package com.communityos.dto;

import lombok.Data;

@Data
public class NoticeRequestDTO {

    private String title;

    private String description;

    private String publishDate;

    private String expiryDate;

    private String createdBy;

    private Long societyId;
}