package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.RowId;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebElement;

public class ExcelUtility {
	public String readingDataFromExcel(String sheetname, int rownum, int cellnum) throws Exception {
		FileInputStream fis = new FileInputStream("./src/test/resources/testData/TestData (1).xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).toString();
		wb.close();
		return data;

	}

	public void writingBackToExcel(String sheetname, int rownum, int cellnum, String cellValue) throws Exception {
		FileInputStream fis = new FileInputStream("./src/test/resources/testData/TestData (1).xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Row row = wb.getSheet(sheetname).getRow(rownum);
		if (row==null) {
			wb.getSheet(sheetname).createRow(rownum).createCell(cellnum).setCellValue(cellValue);
		} else {
			wb.getSheet(sheetname).getRow(rownum).createCell(cellnum).setCellValue(cellValue);
		}
		FileOutputStream fos = new FileOutputStream("./src/test/resources/testData/TestData (1).xlsx");
		wb.write(fos);
		wb.close();

	}

	
}
