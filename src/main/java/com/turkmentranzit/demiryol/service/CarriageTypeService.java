package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.shared.CarriageTypeDto;
import com.turkmentranzit.demiryol.ui.model.CarriageTypeResponseModel;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface CarriageTypeService {
    List<CarriageTypeDto> populateCarriageTypeFromExcelFile(String file)
            throws ExecutionException, InterruptedException;
    CarriageTypeResponseModel search(String query, String filter, Pageable pageable);
}
