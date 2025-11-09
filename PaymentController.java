package com.yashradadiya.societymanager.controller;

import com.yashradadiya.societymanager.model.Payment;
import com.yashradadiya.societymanager.repository.PaymentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins="*")
public class PaymentController {
    private final PaymentRepository repo;
    public PaymentController(PaymentRepository repo){ this.repo = repo; }

    @GetMapping public List<Payment> all(){ return repo.findAll(); }
    @PostMapping public Payment create(@RequestBody Payment p){ return repo.save(p); }
}
