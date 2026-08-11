package com.communityos.dto.society;

import com.communityos.enums.RegistrationStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class SocietyRegistrationResponseDTO {

    private Long id;

    private String societyName;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String adminName;

    private String adminEmail;

    private String adminPhone;

    private Integer totalFlats;

    private RegistrationStatus status;

    private LocalDateTime createdAt;
}