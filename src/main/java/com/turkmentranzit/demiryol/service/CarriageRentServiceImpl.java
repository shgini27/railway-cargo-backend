package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.CarriageRent;
import com.turkmentranzit.demiryol.data.repository.CarriageRentRepository;
import com.turkmentranzit.demiryol.service.task.ReadCarriageRentTask;
import com.turkmentranzit.demiryol.shared.CarriageRentDto;
import com.turkmentranzit.demiryol.ui.model.CarriageRentResponseModel;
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
public class CarriageRentServiceImpl implements CarriageRentService {
    private final CarriageRentRepository carriageRentRepository;
    private final ModelMapper modelMapper;

    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Autowired
    public CarriageRentServiceImpl(CarriageRentRepository carriageRentRepository, ModelMapper modelMapper){
        this.carriageRentRepository = carriageRentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<CarriageRentDto> populateCarriageRentFromExcelFile(String file) throws ExecutionException, InterruptedException {
        File excelFile = new File(file);
        ReadCarriageRentTask task = new ReadCarriageRentTask(excelFile);
        Future<List<CarriageRentDto>> future = executorService.submit(task);

        List<CarriageRent> carriageRentList = Arrays.asList(modelMapper.map(future.get(), CarriageRent[].class));

        carriageRentRepository.deleteAll();
        carriageRentRepository.saveAll(carriageRentList);

        return future.get();
    }

    @Override
    public CarriageRentResponseModel search(String query, String filter, Pageable pageable) {
        Page<CarriageRent> data;
        double totalPages;

        if(filter == null){
            data = carriageRentRepository.findAll(pageable);
            totalPages = Math.ceil((float) carriageRentRepository.count() / pageable.getPageSize());

            List<CarriageRentDto> cargoHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), CarriageRentDto[].class));

            return new CarriageRentResponseModel(cargoHandbookDtoList, pageable.getPageNumber(), totalPages);
        }

        switch (filter){
            case "carriageNo":
                data = carriageRentRepository.findAllByCarriageNoContains(query, pageable);
                totalPages = Math.ceil(carriageRentRepository.countAllByCarriageNoContains(query) / pageable.getPageSize());
                break;
            case "renterName":
                data = carriageRentRepository.findAllByRenterNameContains(query, pageable);
                totalPages = Math.ceil(carriageRentRepository.countAllByRenterNameContains(query) / pageable.getPageSize());
                break;
            case "renterCode":
                data = carriageRentRepository.findAllByRenterCodeContains(query, pageable);
                totalPages = Math.ceil(carriageRentRepository.countAllByRenterCodeContains(query) / pageable.getPageSize());
                break;
            default:
                data = carriageRentRepository.findAll(pageable);
                totalPages = Math.ceil((float) carriageRentRepository.count() / pageable.getPageSize());
                break;
        }

        List<CarriageRentDto> cargoHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), CarriageRentDto[].class));

        return new CarriageRentResponseModel(cargoHandbookDtoList, pageable.getPageNumber(), totalPages);
    }
}
