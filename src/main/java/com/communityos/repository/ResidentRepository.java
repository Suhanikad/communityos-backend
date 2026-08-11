package com.communityos.repository;

import com.communityos.entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResidentRepository
        extends JpaRepository<Resident, Long> {

    List<Resident> findBySocietyId(Long societyId);
}