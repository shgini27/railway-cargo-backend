package com.turkmentranzit.demiryol.data.repository;

import com.turkmentranzit.demiryol.data.CargoHandbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CargoHandbookRepository extends JpaRepository<CargoHandbook, Long> {
    Page<CargoHandbook> findAll(Pageable pageable);
    Page<CargoHandbook> findAllByCodeContains(String code, Pageable pageable);
    Page<CargoHandbook> findAllByRussianNameContains(String russianName, Pageable pageable);
    Page<CargoHandbook> findAllByLatinNameContains(String latinName, Pageable pageable);
    double countAllByCodeContains(String code);
    double countAllByLatinNameContains(String latinName);
    double countAllByRussianNameContains(String russianName);
}
