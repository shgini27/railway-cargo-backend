package com.turkmentranzit.demiryol.data.repository;

import com.turkmentranzit.demiryol.data.RouteHandbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteHandbookRepository extends JpaRepository<RouteHandbook, Long> {
    Page<RouteHandbook> findAll(Pageable pageable);
    Page<RouteHandbook> findAllByCodeContains(String code, Pageable pageable);
    Page<RouteHandbook> findAllByKeyNameContains(String keyName, Pageable pageable);
    Page<RouteHandbook> findAllBySobContains(String sob, Pageable pageable);
    Page<RouteHandbook> findAllByNameContains(String name, Pageable pageable);
    double countAllByCodeContains(String code);
    double countAllByNameContains(String name);
    double countAllByKeyNameContains(String keyName);
    double countAllBySobContains(String sob);
}
