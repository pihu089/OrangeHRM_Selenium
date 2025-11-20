package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelWriter {

    // Write status value into "Status" column
    public static void writeStatus(String filePath, String sheetName, int rowNum, String status) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

            Row headerRow = sheet.getRow(0);
            Row row = sheet.getRow(rowNum);
            if (row == null) throw new RuntimeException("Row " + rowNum + " not found");

            // Find or create "Status" column
            int statusCol = -1;
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                if (headerRow.getCell(i).getStringCellValue().equalsIgnoreCase("Status")) {
                    statusCol = i;
                    break;
                }
            }
            if (statusCol == -1) {
                statusCol = headerRow.getLastCellNum();
                headerRow.createCell(statusCol).setCellValue("Status");
            }

            // Write status value
            Cell cell = row.getCell(statusCol);
            if (cell == null) cell = row.createCell(statusCol);
            cell.setCellValue(status);

            // Save changes
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error writing to Excel file: " + filePath, e);
        }
    }

    // Write employee ID value into "Employee Id" column
    public static void writeEmployeeId(String filePath, String sheetName, int rowNum, String empId) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

            Row headerRow = sheet.getRow(0);
            Row row = sheet.getRow(rowNum);
            if (row == null) throw new RuntimeException("Row " + rowNum + " not found");

            // Find or create "Employee Id" column
            int empIdCol = -1;
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                if (headerRow.getCell(i).getStringCellValue().equalsIgnoreCase("Employee Id")) {
                    empIdCol = i;
                    break;
                }
            }
            if (empIdCol == -1) {
                empIdCol = headerRow.getLastCellNum();
                headerRow.createCell(empIdCol).setCellValue("Employee Id");
            }

            // Write employee ID value
            Cell cell = row.getCell(empIdCol);
            if (cell == null) cell = row.createCell(empIdCol);
            cell.setCellValue(empId);

            // Save changes
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

        } catch (IOException e) {
            throw new RuntimeException("Error writing to Excel file: " + filePath, e);
        }
    }
}