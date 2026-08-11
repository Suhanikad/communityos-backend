package com.communityos.repository;

import com.communityos.entity.Society;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SocietyRepository extends JpaRepository<Society, Long> {

    Optional<Society> findByAdminEmail(String adminEmail);

    Optional<Society> findBySocietyName(String societyName);

}