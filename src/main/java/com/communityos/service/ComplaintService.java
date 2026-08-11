package com.communityos.service;

import com.communityos.dto.ComplaintRequestDTO;
import com.communityos.dto.ComplaintResponseDTO;
import com.communityos.entity.Complaint;
import com.communityos.repository.ComplaintRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    // CREATE COMPLAINT
    public String createComplaint(ComplaintRequestDTO request) {

        Complaint complaint = new Complaint();

        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCategory(request.getCategory());
        complaint.setPriority(request.getPriority());
        complaint.setStatus(request.getStatus());
        complaint.setResidentId(request.getResidentId());
        complaint.setFlatId(request.getFlatId());
        complaint.setSocietyId(request.getSocietyId());

        complaintRepository.save(complaint);

        return "Complaint Created Successfully";
    }

    // GET ALL COMPLAINTS
    public List<ComplaintResponseDTO> getAllComplaints() {

        return complaintRepository.findAll()
                .stream()
                .map(complaint -> ComplaintResponseDTO.builder()
                        .id(complaint.getId())
                        .title(complaint.getTitle())
                        .description(complaint.getDescription())
                        .category(complaint.getCategory())
                        .priority(complaint.getPriority())
                        .status(complaint.getStatus())
                        .residentId(complaint.getResidentId())
                        .flatId(complaint.getFlatId())
                        .societyId(complaint.getSocietyId())
                        .build())
                .collect(Collectors.toList());
    }

    // GET COMPLAINT BY ID
    public ComplaintResponseDTO getComplaintById(Long id) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        return ComplaintResponseDTO.builder()
                .id(complaint.getId())
                .title(complaint.getTitle())
                .description(complaint.getDescription())
                .category(complaint.getCategory())
                .priority(complaint.getPriority())
                .status(complaint.getStatus())
                .residentId(complaint.getResidentId())
                .flatId(complaint.getFlatId())
                .societyId(complaint.getSocietyId())
                .build();
    }

    // UPDATE COMPLAINT
    public String updateComplaint(Long id, ComplaintRequestDTO request) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCategory(request.getCategory());
        complaint.setPriority(request.getPriority());
        complaint.setStatus(request.getStatus());
        complaint.setResidentId(request.getResidentId());
        complaint.setFlatId(request.getFlatId());
        complaint.setSocietyId(request.getSocietyId());

        complaintRepository.save(complaint);

        return "Complaint Updated Successfully";
    }

    // DELETE COMPLAINT
    public String deleteComplaint(Long id) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        complaintRepository.delete(complaint);

        return "Complaint Deleted Successfully";
    }
}