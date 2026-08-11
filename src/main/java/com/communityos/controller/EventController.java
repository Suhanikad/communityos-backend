package com.communityos.controller;

import com.communityos.dto.EventRequestDTO;
import com.communityos.dto.EventResponseDTO;
import com.communityos.service.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // CREATE EVENT
    @PostMapping
    public String createEvent(
            @Valid @RequestBody EventRequestDTO request
    ) {
        return eventService.createEvent(request);
    }

    // GET ALL EVENTS
    @GetMapping
    public List<EventResponseDTO> getAllEvents() {
        return eventService.getAllEvents();
    }

    // GET EVENT BY ID
    @GetMapping("/{id}")
    public EventResponseDTO getEventById(
            @PathVariable Long id
    ) {
        return eventService.getEventById(id);
    }

    // UPDATE EVENT
    @PutMapping("/{id}")
    public String updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventRequestDTO request
    ) {
        return eventService.updateEvent(id, request);
    }

    // DELETE EVENT
    @DeleteMapping("/{id}")
    public String deleteEvent(
            @PathVariable Long id
    ) {
        return eventService.deleteEvent(id);
    }
}