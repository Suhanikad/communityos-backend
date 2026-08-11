package com.communityos.service;

import com.communityos.dto.FlatRequestDTO;
import com.communityos.dto.FlatResponseDTO;
import com.communityos.entity.Flat;
import com.communityos.entity.Society;
import com.communityos.repository.FlatRepository;
import com.communityos.repository.SocietyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlatService {

    private final FlatRepository flatRepository;
    private final SocietyRepository societyRepository;

    public FlatService(FlatRepository flatRepository,
                       SocietyRepository societyRepository) {
        this.flatRepository = flatRepository;
        this.societyRepository = societyRepository;
    }

    // Create Flat
    public String createFlat(FlatRequestDTO request) {

        Society society = societyRepository.findById(request.getSocietyId())
                .orElseThrow(() -> new RuntimeException("Society not found"));

        Flat flat = new Flat();
        flat.setFlatNumber(request.getFlatNumber());
        flat.setFloor(request.getFloor());
        flat.setBlock(request.getBlock());
        flat.setType(request.getType());
        flat.setOwnerName(request.getOwnerName());
        flat.setStatus(request.getStatus());
        flat.setSociety(society);

        flatRepository.save(flat);

        return "Flat Created Successfully";
    }

    // Get All Flats
    public List<FlatResponseDTO> getAllFlats() {

        return flatRepository.findAll()
                .stream()
                .map(flat -> FlatResponseDTO.builder()
                        .id(flat.getId())
                        .flatNumber(flat.getFlatNumber())
                        .floor(flat.getFloor())
                        .block(flat.getBlock())
                        .type(flat.getType())
                        .ownerName(flat.getOwnerName())
                        .status(flat.getStatus())
                        .societyName(flat.getSociety().getSocietyName())
                        .build())
                .collect(Collectors.toList());
    }
}