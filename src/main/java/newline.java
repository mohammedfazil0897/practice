

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class newline {
	
	public static void main(String[] args) {
		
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
		  Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		  Driver.findElement(By.linkText("Inbox")).click();
		  Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		  Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/section[1]/div[1]/div[1]/a[1]")).click();
		  Driver.findElement(By.name("taskId")).click();
		 // Driver.findElement(By.endKeys("10469"));
		 // Driver.findElement(By.xpath("//header/div[2]/div[3]/div[3]/div[1]/div[1]/a[1]/img[1]")).click();
		 // Driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
		  //Driver.findElement(By.xpath("//header/div[2]/div[3]/div[3]/div[1]/div[1]/div[1]/div[1]/div[1]/ul[1]/li[4]/a[1]")).click();
		//span[contains(text(),'')]
	}
}
