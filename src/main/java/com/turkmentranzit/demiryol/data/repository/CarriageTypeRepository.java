package com.turkmentranzit.demiryol.data.repository;

import com.turkmentranzit.demiryol.data.CarriageType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarriageTypeRepository extends JpaRepository<CarriageType, Long> {
    Page<CarriageType> findAllByTypeContains(String type, Pageable pageable);
    Page<CarriageType> findAllByNameContains(String name, Pageable pageable);
    double countAllByTypeContains(String type);
    double countAllByNameContains(String name);
}
