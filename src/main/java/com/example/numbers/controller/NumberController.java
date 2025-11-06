package com.example.numbers.controller;

import com.example.numbers.service.NumberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/numbers")
public class NumberController {
    private final NumberService service;
    public NumberController(NumberService service) { this.service = service; }

    @PostMapping("/{value}")
    public ResponseEntity<List<Long>> add(@PathVariable("value") long value) {
        return ResponseEntity.ok(service.addAndListSorted(value));
    }
}
