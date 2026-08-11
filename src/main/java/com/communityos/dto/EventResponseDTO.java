package com.communityos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventResponseDTO {

    private Long id;

    private String title;

    private String description;

    private LocalDate eventDate;

    private LocalTime eventTime;

    private String venue;

    private String organizer;

    private Integer maxParticipants;

    private Integer registeredCount;

    private String status;

    private Long societyId;
}