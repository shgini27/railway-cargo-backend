package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.CarriageType;
import com.turkmentranzit.demiryol.data.repository.CarriageTypeRepository;
import com.turkmentranzit.demiryol.service.task.ReadCarriageTypeTask;
import com.turkmentranzit.demiryol.shared.CarriageTypeDto;
import com.turkmentranzit.demiryol.ui.model.CarriageTypeResponseModel;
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
public class CarriageTypeServiceImpl implements CarriageTypeService {
    private final CarriageTypeRepository carriageTypeRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public CarriageTypeServiceImpl(CarriageTypeRepository carriageTypeRepository, ModelMapper modelMapper){
        this.carriageTypeRepository = carriageTypeRepository;
        this.modelMapper = modelMapper;
    }

    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    public CarriageTypeResponseModel search(String query, String filter, Pageable pageable) {
        Page<CarriageType> data;
        double totalPages;
        if(filter == null){
            data = carriageTypeRepository.findAll(pageable);
            totalPages = Math.ceil((float) carriageTypeRepository.count() / pageable.getPageSize());

            List<CarriageTypeDto> carriageTypeList = Arrays.asList(modelMapper.map(data.getContent(), CarriageTypeDto[].class));

            return new CarriageTypeResponseModel(carriageTypeList, pageable.getPageNumber(), totalPages);
        }

        switch (filter){
            case "type":
                data = carriageTypeRepository.findAllByTypeContains(query, pageable);
                totalPages = Math.ceil(carriageTypeRepository.countAllByTypeContains(query) / pageable.getPageSize());
                break;
            case "name":
                data = carriageTypeRepository.findAllByNameContains(query, pageable);
                totalPages = Math.ceil(carriageTypeRepository.countAllByNameContains(query) / pageable.getPageSize());
                break;
            default:
                data = carriageTypeRepository.findAll(pageable);
                totalPages = Math.ceil((float) carriageTypeRepository.count() / pageable.getPageSize());
                break;
        }

        List<CarriageTypeDto> carriageTypeList = Arrays.asList(modelMapper.map(data.getContent(), CarriageTypeDto[].class));

        return new CarriageTypeResponseModel(carriageTypeList, pageable.getPageNumber(), totalPages);
    }

    @Override
    public List<CarriageTypeDto> populateCarriageTypeFromExcelFile(String file)
            throws ExecutionException, InterruptedException {
        File excelFile = new File(file);
        ReadCarriageTypeTask task = new ReadCarriageTypeTask(excelFile);
        Future<List<CarriageTypeDto>> future = executorService.submit(task);

        List<CarriageType> carriageTypeList = Arrays.asList(modelMapper.map(future.get(), CarriageType[].class));

        carriageTypeRepository.deleteAll();
        carriageTypeRepository.saveAll(carriageTypeList);

        return future.get();
    }
}
