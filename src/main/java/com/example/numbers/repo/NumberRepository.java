package com.example.numbers.repo;

import com.example.numbers.entity.NumberEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface NumberRepository extends JpaRepository<NumberEntry, Long> {
    @Query("select n.value from NumberEntry n order by n.value asc")
    List<Long> findAllValuesSortedAsc();
}
