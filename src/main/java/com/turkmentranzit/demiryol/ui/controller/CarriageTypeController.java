package com.turkmentranzit.demiryol.ui.controller;

import com.turkmentranzit.demiryol.data.CarriageType;
import com.turkmentranzit.demiryol.service.CarriageTypeService;
import com.turkmentranzit.demiryol.shared.CarriageTypeDto;
import com.turkmentranzit.demiryol.ui.model.CarriageTypeResponseModel;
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
@RequestMapping("/api/carriage-handbook")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class CarriageTypeController {
    @Value("${upload.path}")
    private String uploadPath;

    private final CarriageTypeService carriageTypeService;

    @Autowired
    public CarriageTypeController(CarriageTypeService carriageTypeService){
        this.carriageTypeService = carriageTypeService;
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CarriageTypeResponseModel> getAllCargoHandbooks(
            @PageableDefault(sort = { "id" }, direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String filter
    ){
        return ResponseEntity.ok(carriageTypeService.search(query, filter, pageable));
    }

    @GetMapping(value = "/populate/{code}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<CarriageTypeDto>> populateCarriageType(@PathVariable String code) throws ExecutionException, InterruptedException {
        if(code.trim().equals("shagy")){
            List<CarriageTypeDto> carriageTypeDtoList = carriageTypeService.populateCarriageTypeFromExcelFile(uploadPath + "\\V_SYSNUM.xlsx");
            return ResponseEntity.ok(carriageTypeDtoList);
        }
        //List<CarriageTypeDto> carriageTypeDtoList = carriageTypeService.populateCarriageTypeFromExcelFile(uploadPath + "\\V_SYSNUM.xlsx");
        return ResponseEntity.ok(new ArrayList<>());
    }
}
