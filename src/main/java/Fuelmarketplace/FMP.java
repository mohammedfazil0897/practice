package Fuelmarketplace;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FMP {

	public static void main(String[] args) throws InterruptedException {
// @SuppressWarnings("unused")
ChromeDriver Driver = new ChromeDriver();
 Driver.manage().window().maximize();
 Driver.get("http://hyd.gpinfotech.com/FuelMarketplaceQA/login");
 Thread.sleep(1000);
 //Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
 Driver.findElement(By.xpath("//input[@placeholder='User Name']")).sendKeys("IOT@mailinator.com");
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Gpinfo1234$");
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//button[@type='submit']")).click();
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//body/app-root/div[@class='page-wrapper']/div[@class='content-wrapper nav-show']/div[@class='left-bar']/div[@class='left-bar-nav']/app-nav/div[@class='nav-group']/div[@class='nav-div']/ul/li[@class='parent-nav active']/a[1]")).click();
// Driver.findElement(By.xpath("//span[normalize-space()='tune']")).click();
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//body/app-root/div[@class='page-wrapper']/div[@class='content-wrapper nav-show']/div[@class='left-bar']/div[@class='left-bar-nav']/app-nav/div[@class='nav-group']/div[@class='nav-div'][2]/ul/li[@class='parent-nav active']/ul/li[@class='active']/div[@class='child-nav-item']/a[@class='active']")).click();
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//a[@class='active ext-highlight']")).click();
 Thread.sleep(2000);
 WebElement ddown = Driver.findElement(By.name("province"));
 Select select = new Select(ddown);
 select.selectByValue("number:3");
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//span[contains(text(),'District Municipality')]")).click();
 WebElement ddown1 = Driver.findElement(By.name("districtmun"));
 Select select1 = new Select(ddown1);
 select1.selectByValue("number:105");
 WebElement ddown2 = Driver.findElement(By.name("localmun"));
 Select select2 = new Select(ddown2);
 select2.selectByValue("number:109");
 WebElement ddown3 = Driver.findElement(By.name("SphereofGovernment"));
 Select select3 = new Select(ddown3);
 select3.selectByValue("number:2");
 WebElement ddown4 = Driver.findElement(By.name("ModeOfReportingId"));
 Select select4 = new Select(ddown4);
 select4.selectByValue("number:2");
 WebElement ddown5 = Driver.findElement(By.name("emiinstitution"));
 Select select5 = new Select(ddown5);
 select5.selectByValue("number:15");
 Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[2]/button[1]/i[1]")).click();
 Thread.sleep(3000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
WebElement ddown51 = Driver.findElement(By.name("DoesthePersonReportinghaveanyDocuments"));
Select select51 = new Select(ddown51);
select51.selectByValue("N");
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[2]/ng-form[1]/div[3]/button[1]")).click();
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
WebElement ddown511 = Driver.findElement(By.name("anonymity"));
Select select511 = new Select(ddown511);
select511.selectByValue("number:2");
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[3]/ng-form[1]/div[3]/button[1]")).click();
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
WebElement ddown5111 = Driver.findElement(By.name("arethereanyemergency"));
Select select5111 = new Select(ddown5111);
select5111.selectByValue("N");
//bElement ddown51111 = Driver.findElement(By.name("Drregion"));
//lect select51111 = new Select(ddown51111);
//lect51111.selectByValue("number:2193");
//read.sleep(3000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/ng-form[1]/div[2]")).click();

	}

}
