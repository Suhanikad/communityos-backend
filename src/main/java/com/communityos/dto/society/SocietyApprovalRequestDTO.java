package com.communityos.dto.society;

import com.communityos.enums.RegistrationStatus;
import lombok.Data;

@Data
public class SocietyApprovalRequestDTO {

    private RegistrationStatus status;

}