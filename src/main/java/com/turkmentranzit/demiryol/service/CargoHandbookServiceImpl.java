package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.CargoHandbook;
import com.turkmentranzit.demiryol.data.repository.CargoHandbookRepository;
import com.turkmentranzit.demiryol.service.task.ReadCargoHandbookTask;
import com.turkmentranzit.demiryol.shared.CargoHandbookDto;
import com.turkmentranzit.demiryol.ui.model.CargoHandbookResponseModel;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
public class CargoHandbookServiceImpl implements CargoHandbookService {
    private final CargoHandbookRepository cargoHandbookRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public CargoHandbookServiceImpl(CargoHandbookRepository cargoHandbookRepository, ModelMapper modelMapper){
        this.cargoHandbookRepository = cargoHandbookRepository;
        this.modelMapper = modelMapper;
    }

    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    public List<CargoHandbookDto> populateCargoHandbookFromExcelFile(String file) throws ExecutionException, InterruptedException {
        File excelFile = new File(file);
        ReadCargoHandbookTask readExcelQuotationTask = new ReadCargoHandbookTask(excelFile);
        Future<List<CargoHandbookDto>> future = executorService.submit(readExcelQuotationTask);

        List<CargoHandbook> cargoHandbooks = Arrays.asList(modelMapper.map(future.get(), CargoHandbook[].class));

        cargoHandbookRepository.deleteAll();
        cargoHandbookRepository.saveAll(cargoHandbooks);

        return future.get();
    }

    @Override
    public List<CargoHandbookDto> getAllCargoHandbooks() {
        List<CargoHandbook> users = cargoHandbookRepository.findAll();
        // List<UserResponseModel> responseValue = Arrays.asList(modelMapper.map(userEntityList, UserResponseModel[].class));
        return Arrays.asList(modelMapper.map(users, CargoHandbookDto[].class));
    }

    @Override
    public Page<CargoHandbook> getAllCargoHandbooks(Pageable pageable) {
        return cargoHandbookRepository.findAll(pageable);
    }

    @Override
    public CargoHandbookResponseModel search(String query, String filter, Pageable pageable) {
        Page<CargoHandbook> data;
        double totalPages;

        if(filter == null){
            data = cargoHandbookRepository.findAll(pageable);
            totalPages = Math.ceil((float) cargoHandbookRepository.count() / pageable.getPageSize());

            List<CargoHandbookDto> cargoHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), CargoHandbookDto[].class));

            return new CargoHandbookResponseModel(cargoHandbookDtoList, pageable.getPageNumber(), totalPages);
        }

        switch (filter){
            case "code":
                data = cargoHandbookRepository.findAllByCodeContains(query, pageable);
                totalPages = Math.ceil(cargoHandbookRepository.countAllByCodeContains(query) / pageable.getPageSize());
                break;
            case "russianName":
                data = cargoHandbookRepository.findAllByRussianNameContains(query, pageable);
                totalPages = Math.ceil(cargoHandbookRepository.countAllByRussianNameContains(query) / pageable.getPageSize());
                break;
            case "latinName":
                data = cargoHandbookRepository.findAllByLatinNameContains(query, pageable);
                totalPages = Math.ceil(cargoHandbookRepository.countAllByLatinNameContains(query) / pageable.getPageSize());
                break;
            default:
                data = cargoHandbookRepository.findAll(pageable);
                totalPages = Math.ceil((float) cargoHandbookRepository.count() / pageable.getPageSize());
                break;
        }

        List<CargoHandbookDto> cargoHandbookDtoList = Arrays.asList(modelMapper.map(data.getContent(), CargoHandbookDto[].class));

        return new CargoHandbookResponseModel(cargoHandbookDtoList, pageable.getPageNumber(), totalPages);
    }
}
