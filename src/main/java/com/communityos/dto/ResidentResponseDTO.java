package com.communityos.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
public class ResidentResponseDTO {

    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private String gender;

    private LocalDate dob;

    private String relation;

    private Long flatId;

    private Long societyId;

    private Boolean owner;

    private String status;
}