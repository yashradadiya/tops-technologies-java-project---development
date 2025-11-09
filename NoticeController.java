package com.yashradadiya.societymanager.controller;

import com.yashradadiya.societymanager.model.Notice;
import com.yashradadiya.societymanager.repository.NoticeRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notices")
@CrossOrigin(origins="*")
public class NoticeController {
    private final NoticeRepository repo;
    public NoticeController(NoticeRepository repo){ this.repo = repo; }

    @GetMapping public List<Notice> all(){ return repo.findAll(); }
    @PostMapping public Notice create(@RequestBody Notice n){ return repo.save(n); }
}
