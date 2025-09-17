package Registration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class vnabms {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://hyd.gpinfotech.com/VNABMSStaging/login");
		
		String ExpectedTitle = "BMS";
		WebElement ActualTitle=driver.findElement(By.xpath("//div[text()='BMS']"));
		String Actualtitle =ActualTitle.getText();
		System.out.println(Actualtitle);
		System.out.println(ExpectedTitle);
		
		
		if(ExpectedTitle.equals(Actualtitle))
		{
			System.out.println("Test Passed ");
		}
		else
		{
			System.out.println("Test Failed ");
		}
		driver.close();
		
	}

}