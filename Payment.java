package com.yashradadiya.societymanager.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private double amount;
    private String month;
    private String status;
}
