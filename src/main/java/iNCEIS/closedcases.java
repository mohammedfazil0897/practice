package iNCEIS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class closedcases {
	
	public static void main(String[] args) throws InterruptedException {
		
		//System.setProperty("WebDriver.chrome.driver","E:\Fazil\new worksapace\project\driver");
		ChromeDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();	
		Driver.get("http://197.242.68.26/inceis/home");
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Driver.get("http://197.242.68.26/inceis/login");
		 Driver.findElement(By.name("username")).sendKeys("admin@gpinfotech.com");
		 //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		  Driver.findElement(By.xpath("//input[@id='Pwd']")).sendKeys("Gpinfo1234$");
		  Driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
		  Thread.sleep(2000);
		  //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		  Thread.sleep(2000);
		  Driver.findElement(By.xpath("//span[contains(text(),'Closed Cases')]")).click();
		  Thread.sleep(1000);
		 // Driver.findElement(By.xpath("//tbody/tr[1]/td[5]/span[1]/i[1]")).click();
		  Driver.findElement(By.xpath("//tbody/tr[5]/td[1]/span[1]/a[1]/b[1]/i[1]")).click();
		 // WebElement element = Driver.findElement(By.name("taskId"));
		 // element.sendKeys("10438");
		 // Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/section[1]/div[1]/div[2]/div[3]/div[1]/div[10]/div[1]/button[1]/i[1]")).click();
		  //Driver.findElement(By.xpath("//button[contains(text(),'Alarm Report (Total : 1)')]")).click();
		  //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(700));
		  Thread.sleep(3000);
		//  Driver.findElement(By.xpath("//a[contains(text(),'Incidents')]")).click();
		 // Driver.findElement(By.xpath("//span[contains(text(),'Task History')]")).click();
		  Driver.findElement(By.xpath("//tbody/tr[2]/td[1]/span[1]/a[1]/b[1]/i[1]")).click();
		 
	}
}
