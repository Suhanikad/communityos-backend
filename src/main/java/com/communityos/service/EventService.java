package com.communityos.service;

import com.communityos.dto.EventRequestDTO;
import com.communityos.dto.EventResponseDTO;
import com.communityos.entity.Event;
import com.communityos.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // CREATE EVENT
    public String createEvent(EventRequestDTO request) {

        Event event = new Event();

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setEventTime(request.getEventTime());
        event.setVenue(request.getVenue());
        event.setOrganizer(request.getOrganizer());
        event.setMaxParticipants(request.getMaxParticipants());
        event.setRegisteredCount(0);
        event.setStatus(request.getStatus());
        event.setSocietyId(request.getSocietyId());

        eventRepository.save(event);

        return "Event Created Successfully";
    }

    // GET ALL EVENTS
    public List<EventResponseDTO> getAllEvents() {

        return eventRepository.findAll()
                .stream()
                .map(event -> EventResponseDTO.builder()
                        .id(event.getId())
                        .title(event.getTitle())
                        .description(event.getDescription())
                        .eventDate(event.getEventDate())
                        .eventTime(event.getEventTime())
                        .venue(event.getVenue())
                        .organizer(event.getOrganizer())
                        .maxParticipants(event.getMaxParticipants())
                        .registeredCount(event.getRegisteredCount())
                        .status(event.getStatus())
                        .societyId(event.getSocietyId())
                        .build())
                .collect(Collectors.toList());
    }

    // GET EVENT BY ID
    public EventResponseDTO getEventById(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        return EventResponseDTO.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .eventDate(event.getEventDate())
                .eventTime(event.getEventTime())
                .venue(event.getVenue())
                .organizer(event.getOrganizer())
                .maxParticipants(event.getMaxParticipants())
                .registeredCount(event.getRegisteredCount())
                .status(event.getStatus())
                .societyId(event.getSocietyId())
                .build();
    }

    // UPDATE EVENT
    public String updateEvent(Long id, EventRequestDTO request) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setEventTime(request.getEventTime());
        event.setVenue(request.getVenue());
        event.setOrganizer(request.getOrganizer());
        event.setMaxParticipants(request.getMaxParticipants());
        event.setStatus(request.getStatus());
        event.setSocietyId(request.getSocietyId());

        eventRepository.save(event);

        return "Event Updated Successfully";
    }

    // DELETE EVENT
    public String deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        eventRepository.delete(event);

        return "Event Deleted Successfully";
    }
}