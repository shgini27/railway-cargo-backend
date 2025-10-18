package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.shared.RouteHandbookDto;
import com.turkmentranzit.demiryol.ui.model.RouteHandbookResponseModel;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface RouteHandbookService {
    List<RouteHandbookDto> populateRouteHandbookFromExcelFile(String file)
            throws ExecutionException, InterruptedException;
    RouteHandbookResponseModel search(String query, String filter, Pageable pageable);
}
