package com.trucdnd.volunteerhub.event;


import com.trucdnd.volunteerhub.event.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Integer> {
    List<Event> findByTitleContainingIgnoreCase(String title);
    List<Event> findByManager_Id(Integer managerId);

}
