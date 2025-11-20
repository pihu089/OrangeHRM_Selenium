package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    private Workbook workbook;

    // Load workbook once
    public ExcelReader(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            workbook = new XSSFWorkbook(fis);
        } catch (IOException e) {
            throw new RuntimeException("Error loading Excel file: " + filePath, e);
        }
    }

    // Get single cell value
    public static String getCellValue(String filePath, String sheetName, int rowNum, int colNum) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

            Row row = sheet.getRow(rowNum);
            if (row == null) throw new RuntimeException("Row " + rowNum + " not found");

            Cell cell = row.getCell(colNum);
            if (cell == null) throw new RuntimeException("Cell " + colNum + " not found");

            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);  // handles string, numeric, boolean, date

        } catch (Exception e) {
            throw new RuntimeException("Error while reading Excel: " + e.getMessage(), e);
        }
    }

    // Get all row values as array
    public String[] getRowData(String sheetName, int rowNum) {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

        Row row = sheet.getRow(rowNum);
        if (row == null) throw new RuntimeException("Row " + rowNum + " not found");

        int colCount = row.getPhysicalNumberOfCells();
        String[] data = new String[colCount];

        DataFormatter formatter = new DataFormatter();
        for (int i = 0; i < colCount; i++) {
            Cell cell = row.getCell(i);
            data[i] = (cell != null) ? formatter.formatCellValue(cell) : "";
        }
        return data;
    }

    // Get all rows (skip header)
    public String[][] getSheetData(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

        String[][] data = new String[rowCount - 1][colCount]; // skip header

        DataFormatter formatter = new DataFormatter();
        for (int i = 1; i < rowCount; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < colCount; j++) {
                Cell cell = row.getCell(j);
                data[i - 1][j] = (cell != null) ? formatter.formatCellValue(cell) : "";
            }
        }
        return data;
    }
}