package com.example.numbers.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "number_entries")
public class NumberEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long value;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();
    public NumberEntry() {}
    public NumberEntry(Long value) { this.value = value; }
    public Long getId() { return id; }
    public Long getValue() { return value; }
    public void setValue(Long value) { this.value = value; }
    public Instant getCreatedAt() { return createdAt; }
}
