package com.communityos.controller;

import com.communityos.dto.VisitorRequestDTO;
import com.communityos.dto.VisitorResponseDTO;
import com.communityos.service.VisitorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitors")
public class VisitorController {

    private final VisitorService visitorService;

    public VisitorController(VisitorService visitorService) {
        this.visitorService = visitorService;
    }

    // CREATE VISITOR
    @PostMapping
    public String createVisitor(@RequestBody VisitorRequestDTO request) {
        return visitorService.createVisitor(request);
    }

    // GET ALL VISITORS
    @GetMapping
    public List<VisitorResponseDTO> getAllVisitors() {
        return visitorService.getAllVisitors();
    }

    // GET VISITOR BY ID
    @GetMapping("/{id}")
    public VisitorResponseDTO getVisitorById(@PathVariable Long id) {
        return visitorService.getVisitorById(id);
    }

    // UPDATE VISITOR
    @PutMapping("/{id}")
    public String updateVisitor(@PathVariable Long id,
                                @RequestBody VisitorRequestDTO request) {
        return visitorService.updateVisitor(id, request);
    }

    // DELETE VISITOR
    @DeleteMapping("/{id}")
    public String deleteVisitor(@PathVariable Long id) {
        return visitorService.deleteVisitor(id);
    }
}