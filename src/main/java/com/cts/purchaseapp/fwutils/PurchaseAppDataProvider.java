package com.cts.purchaseapp.fwutils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.lang.reflect.Method;

public class PurchaseAppDataProvider {
    @DataProvider(name="padp")
    public static String[][] getData(Method testMethod){
        ArrayList<String[]> allRowsTestData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream("testdata/purchaseapp.textdata.xlsx")) {
            Workbook wb = WorkbookFactory.create(fis);
            Sheet s = wb.getSheet("Sheet1");
            //wb.getSheetAt(0);   ->  This also works instead of the above line.
            //Sheet s=wb.getSheetAt(0);
            int rowCount = s.getPhysicalNumberOfRows();
            for (int eachRow = 1; eachRow < rowCount; eachRow++) {
                Row r = s.getRow(eachRow);
                int cellCount = r.getPhysicalNumberOfCells();
                String tcn = r.getCell(2).getStringCellValue().trim().replaceAll(" ", "").toLowerCase();
                String tcnrunStatus = r.getCell(3).getStringCellValue();
                if (tcn.equalsIgnoreCase(testMethod.getName().toLowerCase()) && tcnrunStatus.equalsIgnoreCase("Y")) {
                    ArrayList<String> eachRow_allCellsData = new ArrayList<>();

                    for (int eachCell = 4; eachCell < cellCount; eachCell++) {
                        String celldata = r.getCell(eachCell).getStringCellValue();
                        eachRow_allCellsData.add(celldata);
                    }
                    allRowsTestData.add(eachRow_allCellsData.toArray(new String[0]));
                }
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());;
        }
        return allRowsTestData.toArray(new String[0][0]);
    }

}
