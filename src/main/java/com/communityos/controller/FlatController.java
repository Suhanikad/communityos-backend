package com.communityos.controller;

import com.communityos.dto.FlatRequestDTO;
import com.communityos.dto.FlatResponseDTO;
import com.communityos.service.FlatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flats")
public class FlatController {

    private final FlatService flatService;

    public FlatController(FlatService flatService) {
        this.flatService = flatService;
    }

    @PostMapping
    public String createFlat(@RequestBody FlatRequestDTO request) {
        return flatService.createFlat(request);
    }

    @GetMapping
    public List<FlatResponseDTO> getAllFlats() {
        return flatService.getAllFlats();
    }
}