package com.trucdnd.volunteerhub.event;

import com.trucdnd.volunteerhub.event.dto.CreateEventRequest;
import com.trucdnd.volunteerhub.event.dto.EventDto;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    @GetMapping("/mine")
    public List<EventDto> getEvent() {
        return eventService.getMyEvents();
    }

    @PutMapping("/create")
    public ResponseEntity<@NonNull EventDto> createEvent(@Valid @RequestBody CreateEventRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(eventService.addEvent(request));
    }
}
