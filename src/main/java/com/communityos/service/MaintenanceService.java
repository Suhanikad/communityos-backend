package com.communityos.service;

import com.communityos.dto.MaintenanceRequestDTO;
import com.communityos.dto.MaintenanceResponseDTO;
import com.communityos.entity.Maintenance;
import com.communityos.repository.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository) {
        this.maintenanceRepository = maintenanceRepository;
    }

    // CREATE MAINTENANCE
    public String createMaintenance(MaintenanceRequestDTO request) {

        Maintenance maintenance = new Maintenance();

        maintenance.setMonth(request.getMonth());
        maintenance.setAmount(request.getAmount());
        maintenance.setDueDate(request.getDueDate());
        maintenance.setPaymentDate(request.getPaymentDate());
        maintenance.setPaymentStatus(request.getPaymentStatus());
        maintenance.setResidentId(request.getResidentId());
        maintenance.setFlatId(request.getFlatId());
        maintenance.setSocietyId(request.getSocietyId());

        maintenanceRepository.save(maintenance);

        return "Maintenance Created Successfully";
    }

    // GET ALL MAINTENANCE
    public List<MaintenanceResponseDTO> getAllMaintenance() {

        return maintenanceRepository.findAll()
                .stream()
                .map(maintenance -> MaintenanceResponseDTO.builder()
                        .id(maintenance.getId())
                        .month(maintenance.getMonth())
                        .amount(maintenance.getAmount())
                        .dueDate(maintenance.getDueDate())
                        .paymentDate(maintenance.getPaymentDate())
                        .paymentStatus(maintenance.getPaymentStatus())
                        .residentId(maintenance.getResidentId())
                        .flatId(maintenance.getFlatId())
                        .societyId(maintenance.getSocietyId())
                        .build())
                .collect(Collectors.toList());
    }

    // GET MAINTENANCE BY ID
    public MaintenanceResponseDTO getMaintenanceById(Long id) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));

        return MaintenanceResponseDTO.builder()
                .id(maintenance.getId())
                .month(maintenance.getMonth())
                .amount(maintenance.getAmount())
                .dueDate(maintenance.getDueDate())
                .paymentDate(maintenance.getPaymentDate())
                .paymentStatus(maintenance.getPaymentStatus())
                .residentId(maintenance.getResidentId())
                .flatId(maintenance.getFlatId())
                .societyId(maintenance.getSocietyId())
                .build();
    }

    // UPDATE MAINTENANCE
    public String updateMaintenance(Long id, MaintenanceRequestDTO request) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));

        maintenance.setMonth(request.getMonth());
        maintenance.setAmount(request.getAmount());
        maintenance.setDueDate(request.getDueDate());
        maintenance.setPaymentDate(request.getPaymentDate());
        maintenance.setPaymentStatus(request.getPaymentStatus());
        maintenance.setResidentId(request.getResidentId());
        maintenance.setFlatId(request.getFlatId());
        maintenance.setSocietyId(request.getSocietyId());

        maintenanceRepository.save(maintenance);

        return "Maintenance Updated Successfully";
    }

    // DELETE MAINTENANCE
    public String deleteMaintenance(Long id) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance not found"));

        maintenanceRepository.delete(maintenance);

        return "Maintenance Deleted Successfully";
    }
}