package day_40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataintoExcel {
	public static void main(String[] args) throws IOException {
		
		
		
		XSSFWorkbook workbook=new XSSFWorkbook();
		
		XSSFSheet sheet=workbook.createSheet("Data");//create sheet into workbook
		
		//insert data into Data Sheet
		XSSFRow row1=sheet.createRow(0);//create row 1
			row1.createCell(0).setCellValue("Course Name");//create cell 1 and insert data into cell
			row1.createCell(1).setCellValue("Course Price");//create cell 2 and isert data into cell
			
		XSSFRow row2=sheet.createRow(1);//create row 2
			row2.createCell(0).setCellValue("Java");
			row2.createCell(1).setCellValue("5k");
		
		XSSFRow row3=sheet.createRow(2);//create row 3
			row3.createCell(0).setCellValue("C#");
			row3.createCell(1).setCellValue("10k");
			
			FileOutputStream file=new FileOutputStream("/Users/shubham_infinity/Desktop/test1/Apache_POI/test_data/myfile.xlsx");
			
			workbook.write(file);//save workbook into file destination
			
			workbook.close();//close workbook
			
			file.close();//close file
			
	}

}
