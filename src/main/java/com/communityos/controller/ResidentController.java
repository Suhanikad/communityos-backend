package com.communityos.controller;

import com.communityos.dto.ResidentRequestDTO;
import com.communityos.entity.Resident;
import com.communityos.service.ResidentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/residents")
@CrossOrigin(origins = "*")
public class ResidentController {

    @Autowired
    private ResidentService residentService;

    // Get ALL residents
    @GetMapping
    public List<Resident> getAllResidents() {
        return residentService.getAllResidents();
    }

    // Get residents by society
    @GetMapping("/{societyId}")
    public List<Resident> getResidentsBySociety(
            @PathVariable Long societyId
    ) {
        return residentService.getResidentsBySociety(societyId);
    }

    // Add resident
    @PostMapping
    public Resident addResident(
            @RequestBody ResidentRequestDTO request
    ) {
        return residentService.addResident(request);
    }

    // Update resident
    @PutMapping("/{id}")
    public Resident updateResident(
            @PathVariable Long id,
            @RequestBody ResidentRequestDTO request
    ) {
        return residentService.updateResident(id, request);
    }

    // Delete resident
    @DeleteMapping("/{id}")
    public String deleteResident(
            @PathVariable Long id
    ) {
        residentService.deleteResident(id);

        return "Resident Deleted Successfully";
    }
}