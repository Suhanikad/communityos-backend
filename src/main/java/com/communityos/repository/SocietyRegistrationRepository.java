package com.communityos.repository;

import com.communityos.entity.SocietyRegistration;
import com.communityos.enums.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SocietyRegistrationRepository extends JpaRepository<SocietyRegistration, Long> {

    // Check whether admin email already exists
    boolean existsByAdminEmail(String adminEmail);

    // Check whether society name already exists
    boolean existsBySocietyName(String societyName);

    // Find society by name
    Optional<SocietyRegistration> findBySocietyName(String societyName);

    // Get all societies by status
    List<SocietyRegistration> findByStatus(RegistrationStatus status);

    // Find approved society
    Optional<SocietyRegistration> findByIdAndStatus(
            Long id,
            RegistrationStatus status
    );
}