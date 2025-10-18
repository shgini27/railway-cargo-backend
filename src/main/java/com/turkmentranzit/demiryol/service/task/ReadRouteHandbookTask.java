package com.turkmentranzit.demiryol.service.task;

import com.turkmentranzit.demiryol.shared.RouteHandbookDto;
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

public class ReadRouteHandbookTask implements Callable<List<RouteHandbookDto>> {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    private List<RouteHandbookDto> routeHandbookDtoList;
    private File excelFile;

    private DataFormatter dataFormatter;

    public ReadRouteHandbookTask(File excelFile) {
        this.routeHandbookDtoList = new ArrayList<>();
        this.excelFile = excelFile;
        this.dataFormatter = new DataFormatter();
    }

    @Override
    public List<RouteHandbookDto> call() throws Exception {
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
                        RouteHandbookDto routeHandbookDto = new RouteHandbookDto();
                        routeHandbookDto.setCode(dataFormatter.formatCellValue(row.getCell(0)));
                        routeHandbookDto.setSob(dataFormatter.formatCellValue(row.getCell(1)));
                        routeHandbookDto.setName(dataFormatter.formatCellValue(row.getCell(2)));
                        routeHandbookDto.setKeyName(dataFormatter.formatCellValue(row.getCell(3)));

                        routeHandbookDtoList.add(routeHandbookDto);
                    }
                });
                logger.info("Page::: " + i + " is created!");
            }

            // Closing the workbook
            workbook.close();
        }

        return routeHandbookDtoList;
    }
}
