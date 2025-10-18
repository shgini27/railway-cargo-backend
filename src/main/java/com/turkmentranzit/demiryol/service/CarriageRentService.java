package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.shared.CarriageRentDto;
import com.turkmentranzit.demiryol.ui.model.CarriageRentResponseModel;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface CarriageRentService {
    List<CarriageRentDto> populateCarriageRentFromExcelFile(String file)
            throws ExecutionException, InterruptedException;
    CarriageRentResponseModel search(String query, String filter, Pageable pageable);
}
