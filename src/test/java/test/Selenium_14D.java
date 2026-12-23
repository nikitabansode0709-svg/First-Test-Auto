package test;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Selenium_14D {
    public static void main(String[] args) throws IOException {

        // Store data in excell sheet

        String path = "D:/Nikita Bansode/Sheets/Excel_DataFetch.xlsx";
        FileInputStream file = new FileInputStream(path);
        Workbook book = WorkbookFactory.create(file);
        Sheet sheet = book.getSheet("Test1");

        Row row = sheet.createRow(2);
//        Cell cell= row.createCell(0);
//
//        cell.setCellValue("Test_1");

        row.createCell(2).setCellValue(123);
        row.createCell(3).setCellValue("TestData");
        row.createCell(4).setCellValue("12/23/2026");

        FileOutputStream outFile = new FileOutputStream(path);
        book.write(outFile);
        outFile.close();
        book.close();


    }
}
