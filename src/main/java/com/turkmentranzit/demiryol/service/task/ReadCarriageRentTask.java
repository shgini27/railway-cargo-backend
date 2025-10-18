package com.turkmentranzit.demiryol.service.task;

import com.turkmentranzit.demiryol.shared.CarriageRentDto;
import com.turkmentranzit.demiryol.shared.RouteHandbookDto;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class ReadCarriageRentTask implements Callable<List<CarriageRentDto>> {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    private List<CarriageRentDto> carriageRentDtoList;
    private File excelFile;

    private DataFormatter dataFormatter;

    public ReadCarriageRentTask(File excelFile) {
        this.carriageRentDtoList = new ArrayList<>();
        this.excelFile = excelFile;
        this.dataFormatter = new DataFormatter();
    }

    @Override
    public List<CarriageRentDto> call() throws Exception {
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
            //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            for (int i = 0; i < size; i++) {
                Sheet sheet = workbook.getSheetAt(i);
                if(i < 26){
                    sheet.forEach(row -> {
                        if (row.getRowNum() > 0
                                && dataFormatter.formatCellValue(row.getCell(1)) != null
                                && !dataFormatter.formatCellValue(row.getCell(1)).isEmpty()) {
                            CarriageRentDto carriageRentDto = new CarriageRentDto();
                            carriageRentDto.setCarriageNo(dataFormatter.formatCellValue(row.getCell(1)));
                            carriageRentDto.setRenterName(dataFormatter.formatCellValue(row.getCell(2)));
                            carriageRentDto.setRenterCode(dataFormatter.formatCellValue(row.getCell(3)));
                            carriageRentDto.setRentDate(dataFormatter.formatCellValue(row.getCell(4)));

                            String start = "01-01-1970", end = "01-01-1970";
                            carriageRentDto.setReturnDate("");
                            int key = 5;
                            if(dataFormatter.formatCellValue(row.getCell(6)) != null
                                    && !dataFormatter.formatCellValue(row.getCell(6)).isEmpty()){
                                key = 6;
                            }

                            String[] dates = dataFormatter.formatCellValue(row.getCell(key)).trim().split("-", 2);
                            if(dates.length > 1){
                                start = dates[0].replace(".", "-");
                                end = dates[1].replace(".", "-");
                            }

                            if(start.trim().length() < 10){
                                String prefix = start.substring(0, 6);
                                String postfix = start.substring(6);
                                start = prefix + "20" + postfix;
                            }

                            if(end.trim().length() < 10){
                                String prefix = end.substring(0, 6);
                                String postfix = end.substring(6);
                                end = prefix + "20" + postfix;
                            }

                            LocalDateTime startTime = LocalDate.parse(start, formatter).atStartOfDay();
                            LocalDateTime endTime = LocalDate.parse(end, formatter).atStartOfDay();

                            carriageRentDto.setFromDate(startTime);
                            carriageRentDto.setToDate(endTime);

                            carriageRentDtoList.add(carriageRentDto);
                        }
                    });
                    logger.info("Page::: " + i + " is created!");
                }
            }

            // Closing the workbook
            workbook.close();
        }

        return carriageRentDtoList;
    }
}
