package com.turkmentranzit.demiryol.data.repository;

import com.turkmentranzit.demiryol.data.StationHandbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationHandbookRepository extends JpaRepository<StationHandbook, Long> {
    Page<StationHandbook> findAll(Pageable pageable);
    Page<StationHandbook> findAllByCodeContains(String code, Pageable pageable);
    Page<StationHandbook> findAllByRussianNameContains(String russianName, Pageable pageable);
    Page<StationHandbook> findAllByNameContains(String name, Pageable pageable);
    double countAllByCodeContains(String code);
    double countAllByNameContains(String name);
    double countAllByRussianNameContains(String russianName);
}
