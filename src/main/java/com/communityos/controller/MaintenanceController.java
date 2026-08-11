package com.communityos.controller;

import com.communityos.dto.MaintenanceRequestDTO;
import com.communityos.dto.MaintenanceResponseDTO;
import com.communityos.service.MaintenanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    // CREATE MAINTENANCE
    @PostMapping
    public String createMaintenance(@RequestBody MaintenanceRequestDTO request) {
        return maintenanceService.createMaintenance(request);
    }

    // GET ALL MAINTENANCE
    @GetMapping
    public List<MaintenanceResponseDTO> getAllMaintenance() {
        return maintenanceService.getAllMaintenance();
    }

    // GET MAINTENANCE BY ID
    @GetMapping("/{id}")
    public MaintenanceResponseDTO getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    // UPDATE MAINTENANCE
    @PutMapping("/{id}")
    public String updateMaintenance(@PathVariable Long id,
                                    @RequestBody MaintenanceRequestDTO request) {
        return maintenanceService.updateMaintenance(id, request);
    }

    // DELETE MAINTENANCE
    @DeleteMapping("/{id}")
    public String deleteMaintenance(@PathVariable Long id) {
        return maintenanceService.deleteMaintenance(id);
    }
}