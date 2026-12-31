package com.example.ticketing;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
public class EventController {

    private final EventRepository eventRepository;

    public EventController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @GetMapping("/api/events")
    public List<Event> getEvents() {
        return eventRepository.findAll();
    }

    @PostMapping("/api/events/{id}/book")
    public Event bookSeat (@PathVariable int id) {
        Event event = eventRepository.findById(id).orElseThrow();
        event.bookSeat();
        return eventRepository.save(event);
    }
}
