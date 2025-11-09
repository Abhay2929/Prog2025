package com.qa.utility;


import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtil {

    public static Object[][] getTestData(String sheetName) {
        Object[][] data = null;
        try {
            FileInputStream file = new FileInputStream("src/test/resources/RegisterData.xlsx");
            Workbook workbook = WorkbookFactory.create(file);
            Sheet sheet = workbook.getSheet(sheetName);
            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getLastCellNum();
            data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
                }
            }
            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}
