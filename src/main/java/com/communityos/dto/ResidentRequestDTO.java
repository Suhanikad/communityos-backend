package com.communityos.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ResidentRequestDTO {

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