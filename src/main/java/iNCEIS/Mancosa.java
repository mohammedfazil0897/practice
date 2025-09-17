package iNCEIS;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mancosa {
	
	public static void main(String[] args) throws InterruptedException {
		
		//System.setProperty("WebDriver.chrome.driver","E:\Fazil\new worksapace\project\driver");
		ChromeDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();	
		Driver.get("http://197.189.226.202/SISUAT/home");
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Driver.get("http://197.242.68.26/inceis/login");
		 Driver.findElement(By.name("username")).sendKeys("manmis.admin");
		 Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		  Driver.findElement(By.xpath("//input[@id='Pwd']")).sendKeys("Gpinfo1234$");
		  Driver.findElement(By.xpath("//button[@id='LoginBtn']")).click();
		  //Thread.sleep(2000);
		  //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		 // Driver.findElement(By.linkText("Inbox")).click();
		 // Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/section[1]/div[1]/div[1]/a[1]")).click();
		  //WebElement element = Driver.findElement(By.name("taskId"));
		 // element.sendKeys("10439");
		//  Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/section[1]/div[1]/div[2]/div[3]/div[1]/div[10]/div[1]/button[1]/i[1]")).click();
		 // Driver.findElement(By.xpath("//button[contains(text(),'Alarm Report (Total : 1)')]")).click();
		  //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70000));
		//  Thread.sleep(7000);
		 // Driver.findElement(By.xpath("//a[contains(text(),'Incidents')]")).click();
	}
}
