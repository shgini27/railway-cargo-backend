package com.turkmentranzit.demiryol.ui.controller;

import com.turkmentranzit.demiryol.service.CargoHandbookService;
import com.turkmentranzit.demiryol.shared.CargoHandbookDto;
import com.turkmentranzit.demiryol.ui.model.CargoHandbookResponseModel;
import org.modelmapper.ModelMapper;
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
@RequestMapping("/api/cargo-handbook")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class CargoHandbookController {
    private final float CARGO_HANDBOOK_TOTAL_PAGE = 10;

    @Value("${upload.path}")
    private String uploadPath;

    private final CargoHandbookService cargoHandbookService;
    private final ModelMapper modelMapper;

    @Autowired
    public CargoHandbookController(CargoHandbookService cargoHandbookService, ModelMapper modelMapper){
        this.cargoHandbookService = cargoHandbookService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CargoHandbookResponseModel> getAllCargoHandbooks(
            @PageableDefault(sort = { "id" }, direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String filter
    ){
        return ResponseEntity.ok(cargoHandbookService.search(query, filter, pageable));
    }

    @GetMapping(value = "/populate/{code}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<CargoHandbookDto>> populateCargoHandbook(@PathVariable String code) throws ExecutionException, InterruptedException {
        System.out.println(uploadPath + "\\V_GRUZ.xlsx");
        if(code.trim().equals("shagy")){
            List<CargoHandbookDto> cargoHandbookDtoList = cargoHandbookService.populateCargoHandbookFromExcelFile(uploadPath + "\\V_GRUZ.xlsx");
            return ResponseEntity.ok(cargoHandbookDtoList);
        }
        //List<CargoHandbookDto> cargoHandbookDtoList = cargoHandbookService.populateCargoHandbookFromExcelFile(uploadPath + "\\V_GRUZ.xlsx");
        return ResponseEntity.ok(new ArrayList<>());
    }
}
