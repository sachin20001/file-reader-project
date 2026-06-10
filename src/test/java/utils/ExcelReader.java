package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    private Workbook workbook;

    public ExcelReader(String filePath){
        try{
            FileInputStream fls=new FileInputStream(filePath);
            workbook=new XSSFWorkbook(fls);
        }
        catch (IOException e){
            throw new RuntimeException("Could not read excel file");
        }
    }

    public String getCellData(String sheetName,int rowNum,int colNum){
        Sheet sheet=workbook.getSheet(sheetName);
        Row row=sheet.getRow(rowNum);
        Cell cell=row.getCell(colNum);
        return cell.toString();
    }

    public int getRowCount(String sheetName){
        return workbook.getSheet(sheetName).getLastRowNum()+1;
    }

    public int getColumnCount(String sheetName){
        return workbook.getSheet(sheetName).getRow(0).getLastCellNum();
    }

    public void closeWorkbook(){
        try {
            workbook.close();
        }
        catch (IOException e)
        {

            throw new RuntimeException("Could not close the workbook",e);
        }
    }

    public void printSheet(String sheetName)
    {
        int rowCount=getRowCount(sheetName);
        int colCount=getColumnCount(sheetName);
        System.out.println(rowCount+" "+colCount);

        for(int i=0;i<rowCount;i++)
        {
            for(int j=0;j<colCount;j++)
            {
                System.out.print("| "+getCellData(sheetName,i,j)+" |");
            }
            System.out.println();
        }
    }

    public Object[][] getData(String sheetName){
        int rowCount=getRowCount(sheetName);
        int colCount=getColumnCount(sheetName);

        Object objects[][]=new Object[rowCount-1][colCount];

        for (int i=1;i<rowCount;i++)
            for(int j=0;j<colCount;j++)
            {
                objects[i-1][j]=getCellData(sheetName,i,j);
            }

        return objects;
    }


}
