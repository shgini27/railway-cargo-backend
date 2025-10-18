package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.shared.StationHandbookDto;
import com.turkmentranzit.demiryol.ui.model.StationHandbookResponseModel;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface StationHandbookService {
    List<StationHandbookDto> populateStationHandbookFromExcelFile(String file)
            throws ExecutionException, InterruptedException;
    StationHandbookResponseModel search(String query, String filter, Pageable pageable);
}
