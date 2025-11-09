package com.yashradadiya.societymanager.controller;

import com.yashradadiya.societymanager.model.Event;
import com.yashradadiya.societymanager.repository.EventRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins="*")
public class EventController {
    private final EventRepository repo;
    public EventController(EventRepository repo){ this.repo = repo; }

    @GetMapping public List<Event> all(){ return repo.findAll(); }
    @PostMapping public Event create(@RequestBody Event e){ return repo.save(e); }
}
