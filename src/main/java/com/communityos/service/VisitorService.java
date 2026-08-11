package com.communityos.service;

import com.communityos.dto.VisitorRequestDTO;
import com.communityos.dto.VisitorResponseDTO;
import com.communityos.entity.Visitor;
import com.communityos.repository.VisitorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VisitorService {

    private final VisitorRepository visitorRepository;

    public VisitorService(VisitorRepository visitorRepository) {
        this.visitorRepository = visitorRepository;
    }

    // CREATE VISITOR
    public String createVisitor(VisitorRequestDTO request) {

        Visitor visitor = new Visitor();

        visitor.setVisitorName(request.getVisitorName());
        visitor.setPhone(request.getPhone());
        visitor.setPurpose(request.getPurpose());
        visitor.setVehicleNumber(request.getVehicleNumber());
        visitor.setCheckInTime(request.getCheckInTime());
        visitor.setCheckOutTime(request.getCheckOutTime());
        visitor.setStatus(request.getStatus());
        visitor.setResidentId(request.getResidentId());
        visitor.setFlatId(request.getFlatId());
        visitor.setSocietyId(request.getSocietyId());

        visitorRepository.save(visitor);

        return "Visitor Created Successfully";
    }

    // GET ALL VISITORS
    public List<VisitorResponseDTO> getAllVisitors() {

        return visitorRepository.findAll()
                .stream()
                .map(visitor -> VisitorResponseDTO.builder()
                        .id(visitor.getId())
                        .visitorName(visitor.getVisitorName())
                        .phone(visitor.getPhone())
                        .purpose(visitor.getPurpose())
                        .vehicleNumber(visitor.getVehicleNumber())
                        .checkInTime(visitor.getCheckInTime())
                        .checkOutTime(visitor.getCheckOutTime())
                        .status(visitor.getStatus())
                        .residentId(visitor.getResidentId())
                        .flatId(visitor.getFlatId())
                        .societyId(visitor.getSocietyId())
                        .build())
                .collect(Collectors.toList());
    }

    // GET VISITOR BY ID
    public VisitorResponseDTO getVisitorById(Long id) {

        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        return VisitorResponseDTO.builder()
                .id(visitor.getId())
                .visitorName(visitor.getVisitorName())
                .phone(visitor.getPhone())
                .purpose(visitor.getPurpose())
                .vehicleNumber(visitor.getVehicleNumber())
                .checkInTime(visitor.getCheckInTime())
                .checkOutTime(visitor.getCheckOutTime())
                .status(visitor.getStatus())
                .residentId(visitor.getResidentId())
                .flatId(visitor.getFlatId())
                .societyId(visitor.getSocietyId())
                .build();
    }

    // UPDATE VISITOR
    public String updateVisitor(Long id, VisitorRequestDTO request) {

        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        visitor.setVisitorName(request.getVisitorName());
        visitor.setPhone(request.getPhone());
        visitor.setPurpose(request.getPurpose());
        visitor.setVehicleNumber(request.getVehicleNumber());
        visitor.setCheckInTime(request.getCheckInTime());
        visitor.setCheckOutTime(request.getCheckOutTime());
        visitor.setStatus(request.getStatus());
        visitor.setResidentId(request.getResidentId());
        visitor.setFlatId(request.getFlatId());
        visitor.setSocietyId(request.getSocietyId());

        visitorRepository.save(visitor);

        return "Visitor Updated Successfully";
    }

    // DELETE VISITOR
    public String deleteVisitor(Long id) {

        Visitor visitor = visitorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        visitorRepository.delete(visitor);

        return "Visitor Deleted Successfully";
    }
}