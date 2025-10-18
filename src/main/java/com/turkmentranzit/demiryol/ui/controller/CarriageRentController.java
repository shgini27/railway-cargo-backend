package com.turkmentranzit.demiryol.ui.controller;

import com.turkmentranzit.demiryol.service.CarriageRentService;
import com.turkmentranzit.demiryol.shared.CarriageRentDto;
import com.turkmentranzit.demiryol.ui.model.CarriageRentResponseModel;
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
@RequestMapping("/api/carriage-rent")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class CarriageRentController {
    @Value("${upload.path}")
    private String uploadPath;

    private final CarriageRentService carriageRentService;

    @Autowired
    public CarriageRentController(CarriageRentService carriageRentService){
        this.carriageRentService = carriageRentService;
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<CarriageRentResponseModel> getAllCargoHandbooks(
            @PageableDefault(sort = { "id" }, direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String filter
    ){
        return ResponseEntity.ok(carriageRentService.search(query, filter, pageable));
    }

    @GetMapping(value = "/populate/{code}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<CarriageRentDto>> populateCarriageType(@PathVariable String code) throws ExecutionException, InterruptedException {
        if(code.trim().equals("shagy")){
            List<CarriageRentDto> carriageRentDtoList = carriageRentService.populateCarriageRentFromExcelFile(uploadPath + "\\ARVAG_TRK.xlsx");
            return ResponseEntity.ok(carriageRentDtoList);
        }
        //List<CarriageRentDto> carriageRentDtoList = carriageRentService.populateCarriageRentFromExcelFile(uploadPath + "\\ARVAG_TRK.xlsx");
        return ResponseEntity.ok(new ArrayList<>());
    }
}
