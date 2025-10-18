package com.turkmentranzit.demiryol.data.repository;

import com.turkmentranzit.demiryol.data.CarriageRent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarriageRentRepository extends JpaRepository<CarriageRent, Long> {
    Page<CarriageRent> findAllByCarriageNoContains(String carriageNo, Pageable pageable);
    Page<CarriageRent> findAllByRenterNameContains(String renterName, Pageable pageable);
    Page<CarriageRent> findAllByRenterCodeContains(String renterCode, Pageable pageable);
    double countAllByCarriageNoContains(String carriageNo);
    double countAllByRenterNameContains(String renterName);
    double countAllByRenterCodeContains(String renterCode);
}
