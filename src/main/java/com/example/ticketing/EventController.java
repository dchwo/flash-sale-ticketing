package com.example.ticketing;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class EventController {

    record Event(int id, String name, int seatsLeft) {}

    @GetMapping("/api/events")
    public List<Event> getEvents() {
        return List.of(
            new Event(1, "Launch Night Concert", 100),
            new Event(2, "Main Event Concert", 300)
        );
    }
}
