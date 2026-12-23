package test;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;

public class Selenium_14_Excel {

    public static void main(String[] args) throws IOException {

        // Excel sheet data fetch    --------------Without method chaining

        String path = "D:/Nikita Bansode/Sheets/Excel_DataFetch.xlsx";

        FileInputStream file = new FileInputStream(path);

        Workbook book = WorkbookFactory.create(file);

        Sheet sheet = book.getSheet("DemoTest");

       // int LastRowNum = sheet.getLastRowNum();   // it starts from 1,2,3....
        Row row = sheet.getRow(2);

        Short LastCellNum = row.getLastCellNum();   // its starts from 0,1,2,3....
        Cell cell = row.getCell(5);

        // to get data from cell
      //  String data = cell.getStringCellValue();
       double data1 = cell.getNumericCellValue();
    //      Date data2 = cell.getDateCellValue();

    //    System.out.println(data);
        System.out.println(data1);
    //    System.out.println(data2);

       // file.close();

        // Excel sheet data fetch    --------------With method chaining
//
//        String path = "D:/Nikita Bansode/Sheets/Excel_DataFetch.xlsx";
//        FileInputStream file = new FileInputStream(path);
//      //  double Values = WorkbookFactory.create(file).getSheet("DemoTest").getRow(5).getCell(5).getNumericCellValue();
      //  System.out.println(Values);


//        // Task 1 - last cell and row
//      //  int lastRowNum =
//        double Values = WorkbookFactory.create(file).getSheet("DemoTest").getLastRowNum();
//        System.out.println(Values);




    }
}
