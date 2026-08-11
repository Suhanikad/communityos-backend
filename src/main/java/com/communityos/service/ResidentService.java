package com.communityos.service;

import com.communityos.dto.ResidentRequestDTO;
import com.communityos.entity.Resident;
import com.communityos.repository.ResidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResidentService {

    @Autowired
    private ResidentRepository residentRepository;

    public List<Resident> getAllResidents() {
        return residentRepository.findAll();
    }

    public List<Resident> getResidentsBySociety(Long societyId) {
        return residentRepository.findBySocietyId(societyId);
    }

    public Resident addResident(ResidentRequestDTO request) {

        Resident resident = new Resident();

        resident.setFullName(request.getFullName());
        resident.setEmail(request.getEmail());
        resident.setPhone(request.getPhone());
        resident.setGender(request.getGender());
        resident.setDob(request.getDob());
        resident.setRelation(request.getRelation());
        resident.setFlatId(request.getFlatId());
        resident.setSocietyId(request.getSocietyId());
        resident.setOwner(request.getOwner());
        resident.setStatus(
                request.getStatus() != null
                        ? request.getStatus()
                        : "ACTIVE"
        );

        return residentRepository.save(resident);
    }

    public Resident updateResident(
            Long id,
            ResidentRequestDTO request
    ) {

        Resident resident = residentRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Resident not found"
                        )
                );

        resident.setFullName(request.getFullName());
        resident.setEmail(request.getEmail());
        resident.setPhone(request.getPhone());
        resident.setGender(request.getGender());
        resident.setDob(request.getDob());
        resident.setRelation(request.getRelation());
        resident.setFlatId(request.getFlatId());
        resident.setSocietyId(request.getSocietyId());
        resident.setOwner(request.getOwner());

        if (request.getStatus() != null) {
            resident.setStatus(request.getStatus());
        }

        return residentRepository.save(resident);
    }

    public void deleteResident(Long id) {

        if (!residentRepository.existsById(id)) {
            throw new RuntimeException(
                    "Resident not found"
            );
        }

        residentRepository.deleteById(id);
    }
}