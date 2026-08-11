package com.communityos.dto.society;

import lombok.Data;

@Data
public class SocietyRegistrationRequestDTO {

    private String societyName;

    private String address;

    private String city;

    private String state;

    private String pincode;

    private String adminName;

    private String adminEmail;

    private String adminPhone;

    private Integer totalFlats;
}