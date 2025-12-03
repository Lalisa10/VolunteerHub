package com.trucdnd.volunteerhub.event.dto;

import com.trucdnd.volunteerhub.event.model.Event;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter @Setter
@Builder
public class EventDto {
    private Integer id;
    private String title;
    private String description;
    private String category;
    private String location;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;
    private Event.Status status;
}
