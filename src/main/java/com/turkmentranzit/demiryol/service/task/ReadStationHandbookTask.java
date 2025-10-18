package com.turkmentranzit.demiryol.service.task;

import com.turkmentranzit.demiryol.shared.StationHandbookDto;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class ReadStationHandbookTask implements Callable<List<StationHandbookDto>> {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    private List<StationHandbookDto> stationHandbookDtoList;
    private File excelFile;

    private DataFormatter dataFormatter;

    public ReadStationHandbookTask(File excelFile) {
        this.stationHandbookDtoList = new ArrayList<>();
        this.excelFile = excelFile;
        this.dataFormatter = new DataFormatter();
    }

    @Override
    public List<StationHandbookDto> call() throws Exception {
        if (excelFile.exists()) {
            // Creating a Workbook from an Excel file (.xls or .xlsx)
            Workbook workbook = WorkbookFactory.create(excelFile);

            // Retrieving the number of sheets in the Workbook
            logger.info("Total Page::: " + workbook.getNumberOfSheets());

            // Reading each sheets
            workbook.forEach(sheet -> {
                logger.info("Page::: " + sheet.getSheetName());
            });

            int size = workbook.getNumberOfSheets();
            for (int i = 0; i < size; i++) {
                Sheet sheet = workbook.getSheetAt(i);
                sheet.forEach(row -> {
                    if (row.getRowNum() > 0) {
                        StationHandbookDto stationHandbookDto = new StationHandbookDto();
                        stationHandbookDto.setCode(dataFormatter.formatCellValue(row.getCell(0)));
                        stationHandbookDto.setName(dataFormatter.formatCellValue(row.getCell(1)));
                        stationHandbookDto.setRoute(dataFormatter.formatCellValue(row.getCell(2)));
                        stationHandbookDto.setCountry(dataFormatter.formatCellValue(row.getCell(3)));
                        stationHandbookDto.setAdministration(dataFormatter.formatCellValue(row.getCell(4)));
                        stationHandbookDto.setPassport(dataFormatter.formatCellValue(row.getCell(5)));
                        stationHandbookDto.setRussianName(dataFormatter.formatCellValue(row.getCell(6)));

                        stationHandbookDtoList.add(stationHandbookDto);
                    }
                });
                logger.info("Page::: " + i + " is created!");
            }

            // Closing the workbook
            workbook.close();
        }

        return stationHandbookDtoList;
    }
}
