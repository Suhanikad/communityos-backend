package com.communityos.service;

import com.communityos.dto.SocietyRequestDTO;
import com.communityos.dto.SocietyResponseDTO;
import com.communityos.entity.Society;
import com.communityos.repository.SocietyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocietyService {

    @Autowired
    private SocietyRepository societyRepository;

    public Society createSociety(SocietyRequestDTO request) {

        Society society = new Society();

        society.setSocietyName(request.getSocietyName());
        society.setAddress(request.getAddress());
        society.setCity(request.getCity());
        society.setState(request.getState());
        society.setPincode(request.getPincode());
        society.setAdminEmail(request.getAdminEmail());

        return societyRepository.save(society);
    }

    public List<Society> getAllSocieties() {
        return societyRepository.findAll();
    }

    public List<SocietyResponseDTO> searchSocieties(String keyword) {

        return societyRepository.findAll()
                .stream()
                .filter(s ->
                        s.getSocietyName().toLowerCase().contains(keyword.toLowerCase())
                )
                .map(s ->
                        new SocietyResponseDTO(
                                s.getId(),
                                s.getSocietyName(),
                                s.getCity()
                        ))
                .collect(Collectors.toList());
    }
}