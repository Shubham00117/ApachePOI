package day_40;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDynamicDataIntoExcel 
{
	public static void main(String[] args) throws IOException 
	{
		
		FileOutputStream file = new FileOutputStream("/Users/shubham_infinity/Desktop/test1/Apache_POI/test_data/myfile_dynamic.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		
		XSSFSheet sheet = workbook.createSheet("Data");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter total number of rows");
		int rows=sc.nextInt();
		System.out.println("Enter total number of columns");
		int column=sc.nextInt();
		
		//insert data into sheet 
		for(int r=0;r<rows;r++) {
			XSSFRow currentRow=sheet.createRow(r);
			for(int c=0;c<=column;c++) {
				XSSFCell currentCell=currentRow.createCell(c);
				currentCell.setCellValue(sc.next());
			}
		}
		
		//read data into sheet
		for(int r=0;r<rows;r++) {
			XSSFRow currentRow=sheet.getRow(r);
			for(int c=0;c<=column;c++) {
				XSSFCell currentCell=currentRow.getCell(c);
//				currentCell.setCellValue(sc.next());
				System.out.print(currentCell.toString());
			}
			System.out.println("\t");
		}
		
		workbook.write(file);
		workbook.close();
		file.close();
	}

}
