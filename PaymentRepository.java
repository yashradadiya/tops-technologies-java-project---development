package com.yashradadiya.societymanager.repository;
import com.yashradadiya.societymanager.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment,Long>{}
