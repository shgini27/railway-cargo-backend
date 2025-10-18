package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.RouteHandbook;
import com.turkmentranzit.demiryol.data.repository.RouteHandbookRepository;
import com.turkmentranzit.demiryol.service.task.ReadRouteHandbookTask;
import com.turkmentranzit.demiryol.shared.RouteHandbookDto;
import com.turkmentranzit.demiryol.ui.model.RouteHandbookResponseModel;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
public class RouteHandbookServiceImpl implements RouteHandbookService{
    private final RouteHandbookRepository routeHandbookRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public RouteHandbookServiceImpl(RouteHandbookRepository routeHandbookRepository, ModelMapper modelMapper){
        this.routeHandbookRepository = routeHandbookRepository;
        this.modelMapper = modelMapper;
    }

    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    public List<RouteHandbookDto> populateRouteHandbookFromExcelFile(String file) throws ExecutionException, InterruptedException {
        File excelFile = new File(file);
        ReadRouteHandbookTask task = new ReadRouteHandbookTask(excelFile);
        Future<List<RouteHandbookDto>> future = executorService.submit(task);

        List<RouteHandbook> routeHandbookList = Arrays.asList(modelMapper.map(future.get(), RouteHandbook[].class));

        routeHandbookRepository.deleteAll();
        routeHandbookRepository.saveAll(routeHandbookList);

        return future.get();
    }

    @Override
    public RouteHandbookResponseModel search(String query, String filter, Pageable pageable) {
        Page<RouteHandbook> data;
        double totalPages;

        if(filter == null){
            data = routeHandbookRepository.findAll(pageable);
            totalPages = Math.ceil((float) routeHandbookRepository.count() / pageable.getPageSize());

            List<RouteHandbookDto> cargoHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), RouteHandbookDto[].class));

            return new RouteHandbookResponseModel(cargoHandbookDtoList, pageable.getPageNumber(), totalPages);
        }

        switch (filter){
            case "code":
                data = routeHandbookRepository.findAllByCodeContains(query, pageable);
                totalPages = Math.ceil(routeHandbookRepository.countAllByCodeContains(query) / pageable.getPageSize());
                break;
            case "keyName":
                data = routeHandbookRepository.findAllByKeyNameContains(query, pageable);
                totalPages = Math.ceil(routeHandbookRepository.countAllByKeyNameContains(query) / pageable.getPageSize());
                break;
            case "name":
                data = routeHandbookRepository.findAllByNameContains(query, pageable);
                totalPages = Math.ceil(routeHandbookRepository.countAllByNameContains(query) / pageable.getPageSize());
                break;
            case "sob":
                data = routeHandbookRepository.findAllBySobContains(query, pageable);
                totalPages = Math.ceil(routeHandbookRepository.countAllBySobContains(query) / pageable.getPageSize());
                break;
            default:
                data = routeHandbookRepository.findAll(pageable);
                totalPages = Math.ceil((float) routeHandbookRepository.count() / pageable.getPageSize());
                break;
        }

        List<RouteHandbookDto> stationHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), RouteHandbookDto[].class));

        return new RouteHandbookResponseModel(stationHandbookDtoList, pageable.getPageNumber(), totalPages);
    }
}
