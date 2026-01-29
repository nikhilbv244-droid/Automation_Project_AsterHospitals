package utility_Aster;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utility {
 public static String getCellValue(String xlPath, String sheet,int rowNum,int colNum) throws IOException
 {FileInputStream file=new FileInputStream(xlPath);
	XSSFWorkbook wb=new XSSFWorkbook(file);
	XSSFCell cell=wb.getSheet(sheet).getRow(rowNum).getCell(colNum);
	if(colNum==3)   //For phone number field which is double datatype
	{  double phone= cell.getNumericCellValue();
		String phoneStr = String.valueOf(phone); 	
	    return phoneStr;
	}
	else
	return cell.getStringCellValue();                   //return cell values
 }

 public static int getRowCount(String xlPath, String sheetName) throws IOException {
	 FileInputStream file=new FileInputStream(xlPath);
		XSSFWorkbook wb=new XSSFWorkbook(file);
		return wb.getSheet(sheetName).getLastRowNum();  //to return the number of rows in the Sheet
 }
}
