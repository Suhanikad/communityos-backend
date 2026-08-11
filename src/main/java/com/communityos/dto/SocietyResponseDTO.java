package com.communityos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SocietyResponseDTO {

    private Long id;
    private String societyName;
    private String city;
}