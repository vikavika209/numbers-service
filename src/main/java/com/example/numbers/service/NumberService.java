package com.example.numbers.service;

import com.example.numbers.entity.NumberEntry;
import com.example.numbers.repo.NumberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class NumberService {
    private final NumberRepository repo;
    public NumberService(NumberRepository repo) { this.repo = repo; }

    @Transactional
    public List<Long> addAndListSorted(long value) {
        repo.save(new NumberEntry(value));
        return repo.findAllValuesSortedAsc();
    }
}
