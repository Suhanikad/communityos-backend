package com.communityos.controller;

import com.communityos.dto.society.SocietyApprovalRequestDTO;
import com.communityos.dto.society.SocietyRegistrationRequestDTO;
import com.communityos.dto.society.SocietyRegistrationResponseDTO;
import com.communityos.service.SocietyRegistrationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/society-registration")
@CrossOrigin("*")
public class SocietyRegistrationController {

    private final SocietyRegistrationService service;

    public SocietyRegistrationController(SocietyRegistrationService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String registerSociety(
            @RequestBody SocietyRegistrationRequestDTO request
    ) {
        return service.registerSociety(request);
    }

    @GetMapping("/requests")
    public List<SocietyRegistrationResponseDTO> getAllRequests() {
        return service.getAllRequests();
    }

    @PutMapping("/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestBody SocietyApprovalRequestDTO request
    ) {
        return service.updateStatus(id, request);
    }
}