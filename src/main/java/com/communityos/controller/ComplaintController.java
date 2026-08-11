package com.communityos.controller;

import com.communityos.dto.ComplaintRequestDTO;
import com.communityos.dto.ComplaintResponseDTO;
import com.communityos.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // CREATE COMPLAINT
    @PostMapping
    public String createComplaint(@RequestBody ComplaintRequestDTO request) {
        return complaintService.createComplaint(request);
    }

    // GET ALL COMPLAINTS
    @GetMapping
    public List<ComplaintResponseDTO> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    // GET COMPLAINT BY ID
    @GetMapping("/{id}")
    public ComplaintResponseDTO getComplaintById(@PathVariable Long id) {
        return complaintService.getComplaintById(id);
    }

    // UPDATE COMPLAINT
    @PutMapping("/{id}")
    public String updateComplaint(@PathVariable Long id,
                                  @RequestBody ComplaintRequestDTO request) {
        return complaintService.updateComplaint(id, request);
    }

    // DELETE COMPLAINT
    @DeleteMapping("/{id}")
    public String deleteComplaint(@PathVariable Long id) {
        return complaintService.deleteComplaint(id);
    }
}