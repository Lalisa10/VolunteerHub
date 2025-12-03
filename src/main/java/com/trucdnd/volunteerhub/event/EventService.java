package com.trucdnd.volunteerhub.event;

import com.trucdnd.volunteerhub.event.dto.CreateEventRequest;
import com.trucdnd.volunteerhub.event.dto.EventDto;
import com.trucdnd.volunteerhub.event.model.Event;
import com.trucdnd.volunteerhub.user.UserService;
import com.trucdnd.volunteerhub.user.dto.CreateUserRequest;
import com.trucdnd.volunteerhub.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;
    private final UserService userService;

    public List<EventDto> searchByTitle(String title) {
         return eventRepository.findByTitleContainingIgnoreCase(title)
                 .stream()
                 .map(EventService::mapToEventDto)
                 .toList();
    }

    public List<EventDto> searchByManagerId(Integer managerId) {
        return eventRepository.findByManager_Id(managerId)
                .stream()
                .map(EventService::mapToEventDto)
                .toList();
    }

    public List<EventDto> getMyEvents() {
        int id = userService.getCurrentUser().getId();
        return searchByManagerId(id);
    }

    public EventDto addEvent(CreateEventRequest request) {
        User currentUser = userService.getCurrentUser();
        Event event = Event.builder()
                .title(request.title())
                .description(request.description())
                .category(request.category())
                .location(request.location())
                .startTime(request.start_time())
                .endTime(request.end_time())
                .manager(currentUser)
                .status(Event.Status.pending)
                .build();
        eventRepository.save(event);
        return mapToEventDto(event);
    }



    public static EventDto mapToEventDto(Event event) {
        return EventDto.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .category(event.getCategory())
                .location(event.getLocation())
                .startTime(event.getStartTime())
                .endTime(event.getEndTime())
                .status(event.getStatus())
                .build();
    }
}
