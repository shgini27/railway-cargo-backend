package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.StationHandbook;
import com.turkmentranzit.demiryol.data.repository.StationHandbookRepository;
import com.turkmentranzit.demiryol.service.task.ReadStationHandbookTask;
import com.turkmentranzit.demiryol.shared.StationHandbookDto;
import com.turkmentranzit.demiryol.ui.model.StationHandbookResponseModel;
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
public class StationHandbookServiceImpl implements StationHandbookService {
    private final StationHandbookRepository stationHandbookRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public StationHandbookServiceImpl(StationHandbookRepository stationHandbookRepository, ModelMapper modelMapper){
        this.stationHandbookRepository = stationHandbookRepository;
        this.modelMapper = modelMapper;
    }

    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    public List<StationHandbookDto> populateStationHandbookFromExcelFile(String file) throws ExecutionException, InterruptedException {
        File excelFile = new File(file);
        ReadStationHandbookTask task = new ReadStationHandbookTask(excelFile);
        Future<List<StationHandbookDto>> future = executorService.submit(task);

        List<StationHandbook> stationHandbookDtoList = Arrays.asList(modelMapper.map(future.get(), StationHandbook[].class));

        stationHandbookRepository.deleteAll();
        stationHandbookRepository.saveAll(stationHandbookDtoList);

        return future.get();
    }

    @Override
    public StationHandbookResponseModel search(String query, String filter, Pageable pageable) {
        Page<StationHandbook> data;
        double totalPages;
        if(filter == null){
            data = stationHandbookRepository.findAll(pageable);
            totalPages = Math.ceil((float) stationHandbookRepository.count() / pageable.getPageSize());

            List<StationHandbookDto> stationHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), StationHandbookDto[].class));

            return new StationHandbookResponseModel(stationHandbookDtoList, pageable.getPageNumber(), totalPages);
        }

        switch (filter){
            case "code":
                data = stationHandbookRepository.findAllByCodeContains(query, pageable);
                totalPages = Math.ceil(stationHandbookRepository.countAllByCodeContains(query) / pageable.getPageSize());
                break;
            case "russianName":
                data = stationHandbookRepository.findAllByRussianNameContains(query, pageable);
                totalPages = Math.ceil(stationHandbookRepository.countAllByRussianNameContains(query) / pageable.getPageSize());
                break;
            case "name":
                data = stationHandbookRepository.findAllByNameContains(query, pageable);
                totalPages = Math.ceil(stationHandbookRepository.countAllByNameContains(query) / pageable.getPageSize());
                break;
            default:
                data = stationHandbookRepository.findAll(pageable);
                totalPages = Math.ceil((float) stationHandbookRepository.count() / pageable.getPageSize());
                break;
        }

        List<StationHandbookDto> stationHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), StationHandbookDto[].class));

        return new StationHandbookResponseModel(stationHandbookDtoList, pageable.getPageNumber(), totalPages);
    }
}
