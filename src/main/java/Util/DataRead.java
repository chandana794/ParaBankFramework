package Util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;
import org.testng.annotations.DataProvider;


public class DataRead {
	

	public static Object[][] ExcelRead(int stratRow, int endRow, int startcol, int endcol) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\pvijayku\\Documents\\ParaBank.xlsx");
		XSSFWorkbook WB= new  XSSFWorkbook(fis);
		XSSFSheet Sheet = WB.getSheet("LoginFeature_TestCases");
//		int rows=Sheet.getLastRowNum();
//		int cols = Sheet.getRow(0).getLastCellNum();
		Object [][] data = new Object[endRow-stratRow+1][(endcol-startcol+1)+1+1];//adding 1 extra column to update testresults, and 1 more extra column to store testcase name
		
		for (int i = stratRow; i <= endRow; i++) {

		    data[i - stratRow][0] = i;

		    XSSFRow row = Sheet.getRow(i);

		    data[i - stratRow][1] =
		            (row == null || row.getCell(0) == null)
		                    ? ""
		                    : row.getCell(0).getStringCellValue();

		    for (int j = startcol; j <= endcol; j++) {

		        data[i - stratRow][j - startcol + 2] =
		                (row == null || row.getCell(j) == null)
		                        ? ""
		                        : row.getCell(j).toString();
		    }
		}
		
		
		 return data;	
	}
	
	public static synchronized void Excelwrite(int row, int col,String Status) throws IOException//here synchronized ensures only one thread runs at a time to the excel
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\pvijayku\\Documents\\ParaBank.xlsx");
		XSSFWorkbook WB= new XSSFWorkbook(fis);
		XSSFSheet Sheet = WB.getSheet("LoginFeature_TestCases");
		XSSFRow Row = Sheet.getRow(row);
		    if (Row == null) {
		        Row = Sheet.createRow(row); //If it's null, we MUST create it before we can write to it
		    }

		XSSFCell Cell=Row.getCell(col);
		if (Cell ==null)
		{
			Cell = Row.createCell(col);//If it's null, we MUST create it before we can write to it
		}
		Cell.setCellValue(Status);
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\pvijayku\\Documents\\ParaBank.xlsx");//Open a FileOutputStream to write the workbook back to the disk
		WB.write(fos);
		
		fos.close();
	    WB.close();

	    fis.close();
	}
	
		 
	@DataProvider(name="UserNameOnly",parallel=true)	 
    public Object[][] getUserNameData() throws IOException
    {
    	return ExcelRead(2,5,3,4);
    }
	@DataProvider(name="PasswordOnly",parallel=true)	 
    public Object[][] gePasswordtData() throws IOException
    {
    	return ExcelRead(6,10,4,5);
    }
		 
		

	

}
