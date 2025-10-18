package com.turkmentranzit.demiryol.ui.controller;

import com.turkmentranzit.demiryol.service.StationHandbookService;
import com.turkmentranzit.demiryol.shared.StationHandbookDto;
import com.turkmentranzit.demiryol.ui.model.StationHandbookResponseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/station-handbook")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class StationHandbookController {
    @Value("${upload.path}")
    private String uploadPath;

    private final StationHandbookService stationHandbookService;

    @Autowired
    public StationHandbookController(StationHandbookService stationHandbookService){
        this.stationHandbookService = stationHandbookService;
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<StationHandbookResponseModel> getAllCargoHandbooks(
            @PageableDefault(sort = { "id" }, direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String filter
    ){
        return ResponseEntity.ok(stationHandbookService.search(query, filter, pageable));
    }

    @GetMapping(value = "/populate/{code}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<StationHandbookDto>> populateCargoHandbook(@PathVariable String code) throws ExecutionException, InterruptedException {
        if(code.trim().equals("shagy")){
            List<StationHandbookDto> stationHandbookDtoList = stationHandbookService.populateStationHandbookFromExcelFile(uploadPath + "\\V_STAN.xlsx");
            return ResponseEntity.ok(stationHandbookDtoList);
        }
        //List<StationHandbookDto> stationHandbookDtoList = stationHandbookService.populateStationHandbookFromExcelFile(uploadPath + "\\V_STAN.xlsx");
        return ResponseEntity.ok(new ArrayList<>());
    }
}
