package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.CargoHandbook;
import com.turkmentranzit.demiryol.shared.CargoHandbookDto;
import com.turkmentranzit.demiryol.ui.model.CargoHandbookResponseModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface CargoHandbookService {
    List<CargoHandbookDto> populateCargoHandbookFromExcelFile(String file) throws ExecutionException, InterruptedException;
    List<CargoHandbookDto> getAllCargoHandbooks();
    Page<CargoHandbook> getAllCargoHandbooks(Pageable pageable);
    CargoHandbookResponseModel search(String query, String filter, Pageable pageable);
}
