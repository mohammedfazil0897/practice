package Registration;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class newtag {

	private static Map<String, Object> cooredinatesMap;

	public static void main(String[] args) throws InterruptedException {
// @SuppressWarnings("unused")
ChromeDriver Driver = new ChromeDriver();
 Driver.manage().window().maximize();
 Driver.get("http://197.242.68.26/inceis/home");
 Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 Driver.findElement(By.name("username")).sendKeys("admin@gpinfotech.com");
 Thread.sleep(2000);
 Driver.findElement(By.xpath("//input[@id='Pwd']")).sendKeys("Gpinfo1234$");
 Thread.sleep(2000);
 Driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
 Thread.sleep(2000);
 Driver.findElement(By.xpath("//span[contains(text(),'Transaction')]")).click();
 Thread.sleep(2000);
 Driver.findElement(By.xpath("//a[contains(text(),'Incident or Complaint')]")).click();
 Thread.sleep(2000);
 WebElement ddown = Driver.findElement(By.name("province"));
 Select select = new Select(ddown);
 select.selectByValue("number:3");
 Thread.sleep(1000);
 Driver.findElement(By.xpath("//span[contains(text(),'District Municipality')]")).click();
 Thread.sleep(2000);
 WebElement ddown1 = Driver.findElement(By.name("districtmun"));
 Select select1 = new Select(ddown1);
 select1.selectByValue("number:105");
 Thread.sleep(2000);
 WebElement ddown2 = Driver.findElement(By.name("localmun"));
 Select select2 = new Select(ddown2);
 select2.selectByValue("number:109");
 Thread.sleep(2000);
 WebElement ddown3 = Driver.findElement(By.name("SphereofGovernment"));
 Select select3 = new Select(ddown3);
 select3.selectByValue("number:2");
 Thread.sleep(2000);
 WebElement ddown5 = Driver.findElement(By.name("emiinstitution"));
 Select select5 = new Select(ddown5);
 select5.selectByValue("number:15");
 Thread.sleep(2000);
 WebElement ddown4 = Driver.findElement(By.name("ModeOfReportingId"));
 Select select4 = new Select(ddown4);
 select4.selectByValue("number:2");
 Thread.sleep(2000);
 Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[2]/button[1]/i[1]")).click();
 Thread.sleep(3000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
WebElement ddown6 = Driver.findElement(By.name("DoesthePersonReportinghaveanyDocuments"));
Select select6 = new Select(ddown6);
select6.selectByValue("N");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[2]/ng-form[1]/div[3]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
WebElement ddown7 = Driver.findElement(By.name("anonymity"));
Select select7 = new Select(ddown7);
select7.selectByValue("number:2");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[3]/ng-form[1]/div[3]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
WebElement ddown8 = Driver.findElement(By.name("arethereanyemergency"));
Select select8 = new Select(ddown8);
select8.selectByValue("N");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/ng-form[1]/div[1]/div[4]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//h5[contains(text(),'Get Location')]"));
Thread.sleep(2000);
Actions actions=new Actions(Driver);
actions.moveByOffset(300,300)
.click()
.build()
.perform();
Thread.sleep(2000);
//cooredinatesMap = new HashMap<String, Object>();
//cooredinatesMap.put("latitude", -29.231223016964176);
//cooredinatesMap.put("longitude", 25.434137703125018);
//cooredinatesMap.put("accuracy", 1);
//((ChromeDriver)Driver).executeCdpCommand("Emulation.setGeolocationOverride", cooredinatesMap);
//WebElement element = Driver.findElement(By.xpath("//textarea[@id='Address']"));
//element.sendKeys("3R69+J9 Kgalala, South Africa");
//Thread.sleep(2000);
//WebElement element1 = Driver.findElement(By.xpath("//input[@id='Lattitude']"));
//element1.sendKeys("-28.93839411051049");
//Thread.sleep(2000);
//WebElement element2 = Driver.findElement(By.xpath("//input[@id='Longitude']"));
//element2.sendKeys("26.818415046875018");
//Thread.sleep(2000);
//WebElement element3 = Driver.findElement(By.xpath("//input[@id='LatDecimals']"));
//element3.sendKeys("-28");
//Thread.sleep(2000);
//WebElement element4 = Driver.findElement(By.xpath("//input[@id='LatMinutes']']"));
//element4.sendKeys("60");
//Thread.sleep(2000);
//WebElement element5 = Driver.findElement(By.xpath("//input[@id='LatSeconds']"));
//element5.sendKeys("0");
//Thread.sleep(2000);
//WebElement element6 = Driver.findElement(By.xpath("//input[@id='LongDecimals']"));
//element6.sendKeys("24");
//Thread.sleep(2000);
//WebElement element7 = Driver.findElement(By.xpath("//input[@id='LongMinutes']"));
//element7.sendKeys("30");
//Thread.sleep(2000);
//WebElement element8 = Driver.findElement(By.xpath("//input[@id='LongSeconds']"));
//element8.sendKeys("19");
//Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[1]/div[1]/div[1]/div[1]/div[3]/div[1]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/ng-form[1]/div[3]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
//Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/ng-form[1]/div[1]/div[4]/button[1]")).click();
//WebElement element = Driver.findElement(By.className("pac-target-input"));
//element.sendKeys("France");
Driver.findElement(By.xpath("//span[contains(text(),'Incident Details')]")).click();
Thread.sleep(2000);
WebElement element1112 = Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[5]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/textarea[1]"));
element1112.sendKeys("France");
Thread.sleep(2000);
WebElement ddown9 = Driver.findElement(By.name("suspect"));
Select select9 = new Select(ddown9);
select9.selectByValue("N");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[5]/ng-form[1]/div[1]/div[4]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
WebElement ddown10 = Driver.findElement(By.name("typeofIncidnetRcom"));
Select select10 = new Select(ddown10);
select10.selectByValue("1");
Thread.sleep(2000);
WebElement ddown11 = Driver.findElement(By.name("natureofincidentRcom"));
Select select11 = new Select(ddown11);
select11.selectByValue("number:1");
Thread.sleep(2000);
WebElement ddown12 = Driver.findElement(By.name("hasitbeen"));
Select select12 = new Select(ddown12);
select12.selectByValue("N");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[6]/div[3]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[7]/div[3]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'No')]")).click();
//Driver.findElement(By.xpath("")).click(); 	
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//span[contains(text(),'View Case Details')]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[1]/ng-form[1]/div[2]/button[2]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[2]/ng-form[1]/div[2]/button[2]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[@id='ProgressBlur']/section[1]/div[1]/div[1]/form[1]/div[1]/div[3]/div[1]/div[2]/div[4]/div[1]/div[1]/div[2]/div[3]/div[2]/button[2]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();


	}

	public static Map<String, Object> getCooredinatesMap() {
		return cooredinatesMap;
	}

	public static void setCooredinatesMap(Map<String, Object> cooredinatesMap) {
		newtag.cooredinatesMap = cooredinatesMap;
	}

}
