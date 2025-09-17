package iNCEIS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class newtest {
	
	public static void main(String[] args) throws InterruptedException {
		
		//System.setProperty("WebDriver.chrome.driver","E:\\Fazil\\SE\\workspace\\project\\driver" );
		ChromeDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();	
		Driver.get("http://197.242.68.26/inceis/home");
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Driver.get("http://197.242.68.26/inceis/login");
		 Driver.findElement(By.name("username")).sendKeys("admin@gpinfotech.com");
		 //Driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(20));
		  Driver.findElement(By.xpath("//input[@id='Pwd']")).sendKeys("Gpinfo1234$");
		  Driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
		  Thread.sleep(2000);
		  //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		 Driver.findElement(By.linkText("Inbox")).click();
		
	}
}
