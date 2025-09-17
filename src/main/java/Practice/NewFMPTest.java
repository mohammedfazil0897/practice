package Practice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.JavascriptExecutor;
import java.util.*;
public class NewFMPTest {
  private WebDriver driver;
  private Map<String, Object> vars;
  JavascriptExecutor js;
 // @Before
  public void setUp() {
    driver = new ChromeDriver();
    js = (JavascriptExecutor) driver;
    setVars(new HashMap<String, Object>());
  }
  //@After
  public void tearDown() {
    driver.quit();
  }
  //@Test
  public void newFMP() throws InterruptedException {
    driver.get("http://hyd.gpinfotech.com/FuelMarketplaceQA/login");
    driver.manage().window().setSize(new Dimension(1616, 876));
    driver.findElement(By.name("EmailAddress")).click();
    driver.findElement(By.name("EmailAddress")).sendKeys("iws@mailinator.com");
    driver.findElement(By.name("password")).sendKeys("Gpinfo1234$");
    driver.findElement(By.cssSelector(".btn")).click();
    Thread.sleep(5000);
    driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-nav[1]/div[1]/div[3]/ul[1]/li[1]/a[1]")).click();
    Thread.sleep(4000);
    driver.findElement(By.xpath("//body/app-root[1]/div[1]/div[1]/div[1]/div[1]/app-nav[1]/div[1]/div[3]/ul[1]/li[1]/ul[1]/li[1]/div[1]/a[1]")).click();
    Thread.sleep(3000);
    driver.findElement(By.xpath("//common-header/div[1]/div[2]/button[1]")).click();
    Thread.sleep(2000);
    WebElement ddown1 = driver.findElement(By.xpath("//body/ngb-offcanvas-panel[1]/app-add-iws-stock-placed[1]/form[1]/div[1]/div[2]/div[3]/div[2]/div[1]/div[1]/div[1]/select[1]"));
    Select select1 = new Select(ddown1);
    select1.selectByValue("2: e4e73947-fb51-41cb-8470-397d4b6802b0");
//    Thread.sleep(2000);
//    WebElement ddown2 = driver.findElement(By.xpath("//body/ngb-offcanvas-panel[1]/app-add-iws-stock-placed[1]/form[1]/div[1]/div[2]/div[3]/div[2]/div[2]/div[1]/div[1]/select[1]"));
//    Select select2 = new Select(ddown2);
//    Thread.sleep(8000);
//    select2.selectByValue("35: 193818d3-4a19-4eae-8931-20d0b5918e8a");
    Thread.sleep(8000);
    
    driver.findElement(By.cssSelector(".form-section:nth-child(3) .col-12:nth-child(3) .form-control")).click();
    driver.findElement(By.cssSelector(".col-12:nth-child(3) .ng-dirty")).sendKeys("85695");
    driver.findElement(By.cssSelector(".col-12:nth-child(4) .form-control")).click();
    driver.findElement(By.cssSelector(".col-12:nth-child(4) .form-control")).sendKeys("859");
    driver.findElement(By.cssSelector(".col-12:nth-child(5) .form-select")).click();
    {
      WebElement dropdown = driver.findElement(By.cssSelector(".col-12:nth-child(5) .form-select"));
      dropdown.findElement(By.xpath("//option[. = 'Rwanda']")).click();
    }
    driver.findElement(By.cssSelector(".col-12:nth-child(6) .form-select")).click();
    {
      WebElement dropdown = driver.findElement(By.cssSelector(".col-12:nth-child(6) .form-select"));
      dropdown.findElement(By.xpath("//option[. = 'Franc']")).click();
    }
    driver.findElement(By.cssSelector(".col-12:nth-child(7) .form-control")).click();
    driver.findElement(By.cssSelector(".col-12:nth-child(7) .form-control")).sendKeys("85668");
    driver.findElement(By.cssSelector(".row:nth-child(4) .material-symbols-outlined")).click();
    driver.findElement(By.cssSelector(".ngb-dp-week:nth-child(3) > .ngb-dp-day:nth-child(4) > .btn-light")).click();
    driver.findElement(By.cssSelector(".row:nth-child(5) .material-symbols-outlined")).click();
    {
      WebElement element = driver.findElement(By.cssSelector(".row:nth-child(5) .material-symbols-outlined"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).perform();
    }
    {
      WebElement element = driver.findElement(By.tagName("body"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element, 0, 0).perform();
    }
    driver.findElement(By.cssSelector(".ngb-dp-week:nth-child(3) > .ngb-dp-day:nth-child(5) > .btn-light")).click();
    driver.findElement(By.cssSelector(".row:nth-child(4) .ng-untouched")).click();
    driver.findElement(By.cssSelector(".row:nth-child(4) > .col-12:nth-child(2) .form-control")).sendKeys("12:21");
    driver.findElement(By.cssSelector(".row:nth-child(5)")).click();
    driver.findElement(By.cssSelector(".row:nth-child(5) .ng-untouched")).click();
    driver.findElement(By.cssSelector(".row:nth-child(5) > .col-12:nth-child(2) .form-control")).sendKeys("13:21");
    driver.findElement(By.cssSelector(".row:nth-child(5)")).click();
    driver.findElement(By.cssSelector(".col-12:nth-child(1) > .mb-5 .ng-untouched")).click();
    {
      WebElement dropdown = driver.findElement(By.cssSelector(".col-12:nth-child(1) > .mb-5 .ng-untouched"));
      dropdown.findElement(By.xpath("//option[. = 'Kukatpally']")).click();
    }
    driver.findElement(By.cssSelector(".col-12:nth-child(2) .date-picker > .form-control")).click();
    {
      WebElement element = driver.findElement(By.cssSelector(".col-12:nth-child(2) .material-symbols-outlined"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).perform();
    }
    driver.findElement(By.cssSelector(".col-12:nth-child(2) .material-symbols-outlined")).click();
    {
      WebElement element = driver.findElement(By.tagName("body"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element, 0, 0).perform();
    }
    driver.findElement(By.cssSelector(".ngb-dp-week:nth-child(6) > .ngb-dp-day:nth-child(4) > .btn-light")).click();
    driver.findElement(By.cssSelector(".col-12:nth-child(3) .material-symbols-outlined")).click();
    {
      WebElement element = driver.findElement(By.cssSelector(".col-12:nth-child(3) .material-symbols-outlined"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).perform();
    }
    {
      WebElement element = driver.findElement(By.tagName("body"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element, 0, 0).perform();
    }
    driver.findElement(By.cssSelector(".ngb-dp-week:nth-child(6) > .ngb-dp-day:nth-child(4) > .btn-light")).click();
    driver.findElement(By.cssSelector(".col-sm-6 > .form-floating > .form-select")).click();
    js.executeScript("window.scrollTo(0,0)");
    {
      WebElement element = driver.findElement(By.cssSelector(".slide-form-body"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).clickAndHold().perform();
    }
    {
      WebElement element = driver.findElement(By.cssSelector(".form-section:nth-child(4)"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).release().perform();
    }
    driver.findElement(By.cssSelector(".col-sm-6 > .form-floating > .form-select")).click();
    {
      WebElement dropdown = driver.findElement(By.cssSelector(".col-sm-6 > .form-floating > .form-select"));
      dropdown.findElement(By.xpath("//option[. = 'DAP']")).click();
    }
    driver.findElement(By.cssSelector(".form-section:nth-child(5) .form-select")).click();
    {
      WebElement dropdown = driver.findElement(By.cssSelector(".mb-4 > .ng-dirty"));
      dropdown.findElement(By.xpath("//option[. = 'Final commercial invoice']")).click();
    }
    driver.findElement(By.cssSelector(".ng-dirty > .row .file-upload-field")).click();
    driver.findElement(By.cssSelector(".ng-dirty > .row .file-upload-field")).sendKeys("C:\\fakepath\\new.png");
    driver.findElement(By.cssSelector(".ng-dirty > .row .form-plus-btn")).click();
    driver.findElement(By.cssSelector(".form-section:nth-child(6) .form-select")).click();
    {
      WebElement dropdown = driver.findElement(By.cssSelector(".mb-4 > .ng-dirty"));
      dropdown.findElement(By.xpath("//option[. = 'Deposit payment POP']")).click();
    }
    driver.findElement(By.cssSelector(".ng-dirty > .row .file-upload-field")).click();
    driver.findElement(By.cssSelector(".ng-dirty > .row .file-upload-field")).sendKeys("C:\\fakepath\\new.png");
    driver.findElement(By.cssSelector(".ng-dirty > .row .material-symbols-outlined")).click();
    {
      WebElement element = driver.findElement(By.cssSelector(".ng-dirty > .row .material-symbols-outlined"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element).perform();
    }
    {
      WebElement element = driver.findElement(By.tagName("body"));
      Actions builder = new Actions(driver);
      builder.moveToElement(element, 0, 0).perform();
    }
    driver.findElement(By.cssSelector(".full-border")).click();
    driver.findElement(By.cssSelector(".full-border")).sendKeys("fjfjf");
    driver.findElement(By.cssSelector(".slide-form-btn:nth-child(2)")).click();
    driver.findElement(By.cssSelector(".alert-popup-btn")).click();
  }
public Map<String, Object> getVars() {
	return vars;
}
public void setVars(Map<String, Object> vars) {
	this.vars = vars;
}
}
