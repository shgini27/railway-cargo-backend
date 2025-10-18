package com.turkmentranzit.demiryol.ui.controller;

import com.turkmentranzit.demiryol.service.RouteHandbookService;
import com.turkmentranzit.demiryol.shared.RouteHandbookDto;
import com.turkmentranzit.demiryol.ui.model.RouteHandbookResponseModel;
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
@RequestMapping("/api/route-handbook")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class RouteHandbookController {
    @Value("${upload.path}")
    private String uploadPath;

    private final RouteHandbookService routeHandbookService;

    @Autowired
    public RouteHandbookController(RouteHandbookService routeHandbookService){
        this.routeHandbookService = routeHandbookService;
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<RouteHandbookResponseModel> getAllRouteHandbooks(
            @PageableDefault(sort = { "id" }, direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String filter
    ){
        return ResponseEntity.ok(routeHandbookService.search(query, filter, pageable));
    }

    @GetMapping(value = "/populate/{code}", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<List<RouteHandbookDto>> populateRouteHandbook(@PathVariable String code) throws ExecutionException, InterruptedException {
        if(code.trim().equals("shagy")){
            List<RouteHandbookDto> routeHandbookDtoList = routeHandbookService.populateRouteHandbookFromExcelFile(uploadPath + "\\V_DOR.xlsx");
            return ResponseEntity.ok(routeHandbookDtoList);
        }
        //List<RouteHandbookDto> routeHandbookDtoList = routeHandbookService.populateRouteHandbookFromExcelFile(uploadPath + "\\V_DOR.xlsx");
        return ResponseEntity.ok(new ArrayList<>());
    }
}
