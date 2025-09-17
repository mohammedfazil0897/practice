package Registration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelement {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.get("http://hyd.gpinfotech.com/DepotManagementSystem/login");
		Thread.sleep(2000);
		driver.findElement(By.name("emailaddress")).sendKeys("admin@gpinfotech.com");
		driver.findElement(By.name("password")).sendKeys("Gpinfo1234$");
		driver.findElement(By.className("login-btn")).click();
		
		WebElement actualtitle = driver.findElement(By.className("strong-title"));
		actualtitle.getText();
		System.out.println("actualTitle");
	}

}