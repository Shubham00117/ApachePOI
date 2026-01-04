package day_41;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CitiBank_Calculator {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
		
		driver.manage().window().maximize();
		
		
		WebElement deposit_Amount = driver.findElement(By.xpath("//input[@id='mat-input-0']"));

		WebElement lengthofCD 	  = driver.findElement(By.xpath("//input[@id='mat-input-1']"));

		WebElement interest_rate  = driver.findElement(By.xpath("//input[@id='mat-input-2']"));

		

		WebElement calculate_btn = driver.findElement(By.xpath("//button[@id='CIT-chart-submit']"));

		WebElement compounded_monthly_total = driver.findElement(By.xpath("//span[@id='displayTotalValue']"));
		
		String path="/Users/shubham_infinity/Desktop/test1/Apache_POI/src/main/java/day_41/testdata/caldata2.xlsx";
		int row=XLUtils.getRowCount(path,"sheet1");
		System.out.println("Total row "+row);
		
		for(int r=1;r<=5;r++)
		{
		String xldeposit_Amount		=	XLUtils.getCellData(path, "Sheet1", r, 0);
		String 	xlinterest_rate		=	XLUtils.getCellData(path, "Sheet1", r, 1);
		String xlLengthofCd		= 	XLUtils.getCellData(path, "Sheet1", r, 2);
		String xlcoupoinding_dropdown =XLUtils.getCellData(path, "sheet1", r,3);
		String xlactualcopound_total=XLUtils.getCellData(path, "Sheet1", r, 4);
		
		deposit_Amount.clear();
		lengthofCD.clear();
		interest_rate.clear();
		
		deposit_Amount.sendKeys(xldeposit_Amount);
		lengthofCD.sendKeys(xlLengthofCd);
		interest_rate.sendKeys(xlinterest_rate);
		
		
		driver.findElement(By.xpath("//div[@id='mat-select-value-1']")).click();
		List<WebElement> coupoinding_dropdown = driver.findElements(By.xpath("//div[@id='mat-select-0-panel']//span"));
		for (WebElement options : coupoinding_dropdown) {
			if(options.getText().equals(xlcoupoinding_dropdown))
			{
				options.click();
			}
			
		}
		// ✅ Create explicit wait instance
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// ✅ Apply explicit wait for the Calculate button
		wait.until(ExpectedConditions.elementToBeClickable(calculate_btn));
		calculate_btn.click();
		
		if(compounded_monthly_total.getText().equals(xlactualcopound_total))
		{
			System.out.println("actual total : " +compounded_monthly_total);
			System.out.println("expected total : " +xlactualcopound_total);
			XLUtils.fillGreenColor(path, "Sheet1", r, 5);
		}
		else {
			XLUtils.fillRedColor(path, "heet1", r, 5);
		}
		
		
		}
		
		
		

	}

}
