package com.communityos.controller;

import com.communityos.dto.SocietyRequestDTO;
import com.communityos.dto.SocietyResponseDTO;
import com.communityos.entity.Society;
import com.communityos.service.SocietyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/society")
@CrossOrigin("*")
public class SocietyController {

    @Autowired
    private SocietyService societyService;

    // Create Society
    @PostMapping("/create")
    public Society createSociety(@RequestBody SocietyRequestDTO request) {
        return societyService.createSociety(request);
    }

    // Get All Societies
    @GetMapping("/all")
    public List<Society> getAllSocieties() {
        return societyService.getAllSocieties();
    }

    // Search Society
    @GetMapping("/search")
    public List<SocietyResponseDTO> searchSocieties(
            @RequestParam String keyword) {

        return societyService.searchSocieties(keyword);
    }
}