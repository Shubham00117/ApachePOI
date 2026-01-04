package day_40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file=new FileInputStream("/Users/shubham_infinity/Desktop/test1/Apache_POI/test_data/data.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook(file);//create instance of workbook and pass file path
		
		XSSFSheet sheet= workbook.getSheet("Sheet1");//access the sheet in the attached workbook
		
		int total_rows=sheet.getLastRowNum();//get total row in the excel sheet
		
		int total_column=sheet.getRow(0).getLastCellNum();//get total column in the excel sheet
		
		System.out.println("Total Numbers Of Rows: "+total_rows);//5
		System.out.println("Total Numbers of Column: "+total_column);//4
		
		System.out.println("BookName	PurchasedDate	Amount	Location");
		for(int r=1;r<=total_rows;r++) {
			
			XSSFRow current_row=sheet.getRow(r);//capture row
			for(int c=0;c<total_column;c++) {
				XSSFCell currentCell=current_row.getCell(c);//capture column
				System.out.print("\t"+currentCell.toString());//print value of each cell in row
			}
			System.out.println();
		}
	
		workbook.close();//close workbook instance 
		file.close();//close open file
	}

}
