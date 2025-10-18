package com.turkmentranzit.demiryol.service.task;

import com.turkmentranzit.demiryol.shared.CarriageTypeDto;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class ReadCarriageTypeTask implements Callable<List<CarriageTypeDto>> {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    private List<CarriageTypeDto> carriageTypeDtoList;
    private File excelFile;
    private DataFormatter dataFormatter;

    @Autowired
    public ReadCarriageTypeTask(File excelFile){
        this.carriageTypeDtoList = new ArrayList<>();
        this.excelFile = excelFile;
        this.dataFormatter = new DataFormatter();
    }

    @Override
    public List<CarriageTypeDto> call() throws Exception {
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
                        CarriageTypeDto carriageTypeDto = new CarriageTypeDto();
                        carriageTypeDto.setZone1(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(0))));
                        carriageTypeDto.setZone2a(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(1))));
                        carriageTypeDto.setZone2b(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(2))));
                        carriageTypeDto.setZone3a(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(3))));
                        carriageTypeDto.setZone3b(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(4))));
                        carriageTypeDto.setZone4a(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(5))));
                        carriageTypeDto.setZone4b(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(6))));
                        carriageTypeDto.setZone5a(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(7))));
                        carriageTypeDto.setZone5b(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(8))));
                        carriageTypeDto.setZone6a(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(9))));
                        carriageTypeDto.setZone6b(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(10))));
                        carriageTypeDto.setZone7a(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(11))));
                        carriageTypeDto.setZone7b(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(12))));
                        carriageTypeDto.setType(dataFormatter.formatCellValue(row.getCell(13)));
                        carriageTypeDto.setSort(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(14))));
                        carriageTypeDto.setRodVag(dataFormatter.formatCellValue(row.getCell(15)));
                        carriageTypeDto.setDl(dataFormatter.formatCellValue(row.getCell(16)));
                        carriageTypeDto.setTr1(Float.parseFloat(dataFormatter.formatCellValue(row.getCell(17))));
                        carriageTypeDto.setGr(Float.parseFloat(dataFormatter.formatCellValue(row.getCell(18))));
                        carriageTypeDto.setOsn(dataFormatter.formatCellValue(row.getCell(19)));
                        carriageTypeDto.setUchRod(Integer.parseInt(dataFormatter.formatCellValue(row.getCell(20))));
                        carriageTypeDto.setName(dataFormatter.formatCellValue(row.getCell(21)));
                        carriageTypeDto.setdName(dataFormatter.formatCellValue(row.getCell(22)));

                        String start = carriageTypeDto.getZone1() + "" + carriageTypeDto.getZone2a() +
                                "" + carriageTypeDto.getZone3a() + "" + carriageTypeDto.getZone4a() +
                                "" + carriageTypeDto.getZone5a() + "" + carriageTypeDto.getZone6a() +
                                "" + carriageTypeDto.getZone7a();

                        String end = carriageTypeDto.getZone1() + "" + carriageTypeDto.getZone2b() +
                                "" + carriageTypeDto.getZone3b() + "" + carriageTypeDto.getZone4b() +
                                "" + carriageTypeDto.getZone5b() + "" + carriageTypeDto.getZone6b() +
                                "" + carriageTypeDto.getZone7b();

                        carriageTypeDto.setStartCarriage(Integer.parseInt(start));
                        carriageTypeDto.setEndCarriage(Integer.parseInt(end));

                        carriageTypeDtoList.add(carriageTypeDto);
                    }
                });
                logger.info("Page::: " + i + " is created!");
            }

            // Closing the workbook
            workbook.close();
        }

        return carriageTypeDtoList;
    }
}
