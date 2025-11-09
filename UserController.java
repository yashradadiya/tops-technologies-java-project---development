package com.yashradadiya.societymanager.controller;

import com.yashradadiya.societymanager.model.User;
import com.yashradadiya.societymanager.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins="*")
public class UserController {
    private final UserRepository repo;
    public UserController(UserRepository repo){ this.repo = repo; }

    @GetMapping public List<User> all(){ return repo.findAll(); }
    @PostMapping public User create(@RequestBody User u){ return repo.save(u); }
}
