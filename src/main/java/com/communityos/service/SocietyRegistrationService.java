package com.communityos.service;

import com.communityos.dto.society.SocietyApprovalRequestDTO;
import com.communityos.dto.society.SocietyRegistrationRequestDTO;
import com.communityos.dto.society.SocietyRegistrationResponseDTO;
import com.communityos.entity.Society;
import com.communityos.entity.SocietyRegistration;
import com.communityos.enums.RegistrationStatus;
import com.communityos.repository.SocietyRegistrationRepository;
import com.communityos.repository.SocietyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocietyRegistrationService {

    private final SocietyRegistrationRepository repository;
    private final SocietyRepository societyRepository;

    public SocietyRegistrationService(
            SocietyRegistrationRepository repository,
            SocietyRepository societyRepository
    ) {
        this.repository = repository;
        this.societyRepository = societyRepository;
    }

    // ==========================================
    // REGISTER SOCIETY
    // ==========================================
    public String registerSociety(SocietyRegistrationRequestDTO request) {

        if (repository.existsByAdminEmail(request.getAdminEmail())) {
            throw new RuntimeException("Admin Email already registered.");
        }

        if (repository.existsBySocietyName(request.getSocietyName())) {
            throw new RuntimeException("Society already registered.");
        }

        SocietyRegistration registration = new SocietyRegistration();

        registration.setSocietyName(request.getSocietyName());
        registration.setAddress(request.getAddress());
        registration.setCity(request.getCity());
        registration.setState(request.getState());
        registration.setPincode(request.getPincode());
        registration.setAdminName(request.getAdminName());
        registration.setAdminEmail(request.getAdminEmail());
        registration.setAdminPhone(request.getAdminPhone());
        registration.setTotalFlats(request.getTotalFlats());

        registration.setStatus(RegistrationStatus.PENDING);
        registration.setCreatedAt(LocalDateTime.now());

        repository.save(registration);

        return "Society Registration Request Submitted Successfully";
    }

    // ==========================================
    // GET ALL REQUESTS
    // ==========================================
    public List<SocietyRegistrationResponseDTO> getAllRequests() {

        return repository.findAll()
                .stream()
                .map(registration -> SocietyRegistrationResponseDTO.builder()
                        .id(registration.getId())
                        .societyName(registration.getSocietyName())
                        .address(registration.getAddress())
                        .city(registration.getCity())
                        .state(registration.getState())
                        .pincode(registration.getPincode())
                        .adminName(registration.getAdminName())
                        .adminEmail(registration.getAdminEmail())
                        .adminPhone(registration.getAdminPhone())
                        .totalFlats(registration.getTotalFlats())
                        .status(registration.getStatus())
                        .createdAt(registration.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    // ==========================================
    // GET APPROVED SOCIETIES
    // ==========================================
    public List<SocietyRegistrationResponseDTO> getApprovedSocieties() {

        return repository.findByStatus(RegistrationStatus.APPROVED)
                .stream()
                .map(registration -> SocietyRegistrationResponseDTO.builder()
                        .id(registration.getId())
                        .societyName(registration.getSocietyName())
                        .address(registration.getAddress())
                        .city(registration.getCity())
                        .state(registration.getState())
                        .pincode(registration.getPincode())
                        .adminName(registration.getAdminName())
                        .adminEmail(registration.getAdminEmail())
                        .adminPhone(registration.getAdminPhone())
                        .totalFlats(registration.getTotalFlats())
                        .status(registration.getStatus())
                        .createdAt(registration.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    // ==========================================
    // APPROVE / REJECT SOCIETY
    // ==========================================
    public String updateStatus(Long id, SocietyApprovalRequestDTO request) {

        SocietyRegistration registration = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Society not found"));

        registration.setStatus(request.getStatus());

        repository.save(registration);

        if (request.getStatus() == RegistrationStatus.APPROVED) {

            if (societyRepository.findByAdminEmail(registration.getAdminEmail()).isEmpty()) {

                Society society = new Society();

                society.setSocietyName(registration.getSocietyName());
                society.setAddress(registration.getAddress());
                society.setCity(registration.getCity());
                society.setState(registration.getState());
                society.setPincode(registration.getPincode());
                society.setAdminEmail(registration.getAdminEmail());

                societyRepository.save(society);
            }
        }

        return "Society Status Updated Successfully";
    }
}