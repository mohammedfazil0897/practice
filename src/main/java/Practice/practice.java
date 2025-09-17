package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class practice {

	public static void main(String[] args) throws InterruptedException {
		
//WebDriverManager.chromedriver().setup();
WebDriver Driver = new ChromeDriver();
Driver.manage().window().maximize();
Driver.get(("http://hyd.gpinfotech.com/AssetManagementStaging/login"));
Thread.sleep(3000);
Driver.findElement(By.name("EmailAddress")).sendKeys("admin@gpinfotech.com");
Thread.sleep(3000);
Driver.findElement(By.name("password")).sendKeys("Gpinfo1234$");
Thread.sleep(3000);
Driver.findElement(By.xpath("//body/app-root[1]/div[1]/app-login[1]/div[1]/div[3]/div[1]/div[2]/form[1]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//label[contains(text(),'Transaction')]")).click();
Thread.sleep(3000);
Driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-nav[1]/div[1]/div[4]/ul[1]/li[1]/ul[1]/li[1]/div[1]/a[1]")).click();
	}

}
