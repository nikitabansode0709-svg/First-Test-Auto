package test;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Selenium_14B {
    public static void main(String[] args) throws IOException {


        String path = "D:/Nikita Bansode/Sheets/Excel_DataFetch.xlsx";
        FileInputStream file = new FileInputStream(path);
        Workbook book = WorkbookFactory.create(file);
        Sheet sheet = book.getSheet("Demo");
      //  String data1= WorkbookFactory.create(file).getSheet("Demo");

        for (Row row: sheet){
            for (Cell cell : row){
                String data1 = cell.getStringCellValue();
                System.out.print(data1+" ,");

            }
            System.out.println();
        }


    }
}
