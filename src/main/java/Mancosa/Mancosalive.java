package Mancosa;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.Select;
public class Mancosalive {

	public static void main(String[] args) throws InterruptedException {
		
ChromeDriver Driver = new ChromeDriver();
Driver.manage().window().maximize();
Driver.get("http://197.242.68.26/SMIS/home");
Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
Driver.findElement(By.name("username")).sendKeys("manmis.admin");
Thread.sleep(2000);
Driver.findElement(By.xpath("//input[@id='Pwd']")).sendKeys("Gpinfo1234$");
Thread.sleep(2000);
//Click on login button
Driver.findElement(By.xpath("//button[@id='LoginBtn']")).click();
Thread.sleep(2000);
//click on Enquiry
Driver.findElement(By.xpath("//header/div[1]/div[4]/ul[1]/li[5]/a[1]/i[1]")).click();
Thread.sleep(2000);
//Click on enquires 
Driver.findElement(By.xpath("//header/div[1]/div[4]/ul[1]/li[5]/ul[1]/li[1]/a[1]")).click();
Thread.sleep(2000);
//Click on new Enquiry
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[1]/div[3]/a[1]")).click();
Thread.sleep(2000);
//Click on Intake dropdown 
WebElement ddown = Driver.findElement(By.name("CreateEnquiryIntake"));
Select select = new Select(ddown);
select.selectByValue("number:47");
Thread.sleep(2000);
//Click on mode of study drop down 
WebElement ddown1 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[10]/form[1]/div[1]/div[2]/div[1]/div[2]/div[1]/select[1]"));
Select select1 = new Select(ddown1);
select1.selectByValue("number:1");
Thread.sleep(2000);
//Click on programme category
WebElement ddown2 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[10]/form[1]/div[1]/div[2]/div[1]/div[3]/div[1]/select[1]"));
Select select2 = new Select(ddown2);
select2.selectByValue("number:57");
Thread.sleep(2000);
//Click on programme sub category
WebElement ddown3 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[10]/form[1]/div[1]/div[2]/div[1]/div[4]/div[1]/select[1]"));
Select select3 = new Select(ddown3);
select3.selectByValue("number:19");
Thread.sleep(2000);
//Click on programme
WebElement ddown4 = Driver.findElement(By.name("ddlCreateEnquiryPrograme"));
Select select4 = new Select(ddown4);
select4.selectByValue("number:2053");
Thread.sleep(2000);
//Click on name
Driver.findElement(By.name("txtCreateEnquirySurname")).sendKeys("mudrffuyhs");
Thread.sleep(2000);
//Click on first name
Driver.findElement(By.name("txtCreateEnquiryFirstName")).sendKeys("tusyhryea");
Thread.sleep(2000);
//click on Email
Driver.findElement(By.name("txtCreateEnquiryEmail")).sendKeys("mugreudy4s@mailinator.com");
Thread.sleep(2000);
//Click on country drop down
WebElement ddown5 = Driver.findElement(By.name("ddlCountryCreate"));
Select select5 = new Select(ddown5);
select5.selectByValue("number:33");
Thread.sleep(2000);
//Click on cell
Driver.findElement(By.name("txtCreateEnquiryCell")).sendKeys("9037397009");
Thread.sleep(2000);
//Click on create Enquiry
Driver.findElement(By.className("pop-full-btn")).click();
Thread.sleep(2000);
//Click on Okay button
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);
WebElement ddown6 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[2]/div[1]/select[1]"));
Select select6 = new Select(ddown6);
select6.selectByValue("number:1");
Thread.sleep(2000);
WebElement ddown7 = Driver.findElement(By.name("CampusId"));
Select select7 = new Select(ddown7);
select7.selectByValue("number:4");
Thread.sleep(2000);
WebElement ddown8 = Driver.findElement(By.name("ddlRuralOrUrban"));
Select select8 = new Select(ddown8);
select8.selectByValue("R");
Thread.sleep(2000);
WebElement ddown9 = Driver.findElement(By.name("ddlBasicInfoRegion"));
Select select9 = new Select(ddown9);
select9.selectByValue("number:1573");
Thread.sleep(2000);
WebElement ddown10 = Driver.findElement(By.name("ddlBasicInfoIdType"));
Select select10 = new Select(ddown10);
select10.selectByValue("number:21");
Thread.sleep(2000);
//Passport
Driver.findElement(By.name("ddlBasicInfoIDNumber")).sendKeys("CD88Hfgd3hg5");
Thread.sleep(2000);
//Calendar
Driver.findElement(By.xpath("//input[@name=\"ddlBasicInfoDOB\"]")).click();
Thread.sleep(2000);
WebElement a = Driver.findElement(By.xpath("//th[@class='month-year-heading']"));
while(!a.getText().equals("September 2000"))
{
Driver.findElement(By.xpath("//tbody/tr[1]/th[1]/button[1]/i[1]")).click();
a = Driver.findElement(By.xpath("//th[@class='month-year-heading']"));
 }
Driver.findElement(By.xpath("//tbody/tr[3]/td[4]/button[1]/span[1]")).click();
Thread.sleep(2000);
//Gender
WebElement ddown11 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[23]/div[1]/select[1]"));
Select select11 = new Select(ddown11);
select11.selectByValue("number:16");
Thread.sleep(2000);
//Mode of enquire
WebElement ddown12 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[24]/div[1]/select[1]"));
Select select12 = new Select(ddown12);
select12.selectByValue("number:4858");
Thread.sleep(2000);
//Known medium
WebElement ddown13 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[1]/div[25]/div[1]/select[1]"));
Select select13 = new Select(ddown13);
select13.selectByValue("number:73");
Thread.sleep(2000);
//Save&next
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[1]/ng-form[1]/div[2]/div[1]/div[2]/button[2]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[2]/div[7]/div[1]/div[1]/div[1]")).click();
Thread.sleep(2000);
WebElement ddown14 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[1]/div[1]/div[1]/select[1]"));
Select select14 = new Select(ddown14);
select14.selectByValue("number:301");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[1]/div[1]/input[1]")).sendKeys("14-22/100");
Thread.sleep(2000);
WebElement ddown15 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[5]/div[1]/select[1]"));
Select select15 = new Select(ddown15);
select15.selectByValue("number:33");
Thread.sleep(2000);
WebElement ddown16 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[6]/div[1]/select[1]"));
Select select16 = new Select(ddown16);
select16.selectByValue("number:4");
Thread.sleep(2000);
WebElement ddown17 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[7]/div[1]/select[1]"));
Select select17 = new Select(ddown17);
select17.selectByValue("number:8");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[4]/div[2]/div[8]/div[1]/input[1]")).sendKeys("4001");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[6]/ng-form[1]/div[1]/div[5]/button[2]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[2]/div[19]/button[2]")).click();
Thread.sleep(2000);
WebElement ddown18 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[3]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/select[1]"));
Select select18 = new Select(ddown18);
select18.selectByValue("number:5394");	
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[3]/div[6]/button[2]")).click();	
Thread.sleep(2000);
WebElement ddown19 = Driver.findElement(By.xpath("//select[@id='ExamCentreId']"));
Select select19 = new Select(ddown19);
select19.selectByValue("number:9");
Thread.sleep(2000);
WebElement ddown20 = Driver.findElement(By.xpath("//select[@id='WorkshopId']"));
Select select20 = new Select(ddown20);
select20.selectByValue("number:47");
Thread.sleep(2000);
WebElement ddown21 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/ng-form[1]/div[1]/div[1]/div[3]/div[1]/select[1]"));
Select select21 = new Select(ddown21);
select21.selectByValue("N");
Thread.sleep(2000);
WebElement ddown22 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/ng-form[1]/div[1]/div[1]/div[4]/div[1]/select[1]"));
Select select22 = new Select(ddown22);
select22.selectByValue("Y");
Thread.sleep(2000);
WebElement ddown23 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/select[1]"));
Select select23 = new Select(ddown23);
select23.selectByValue("number:27760");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[1]/div[1]/input[1]")).sendKeys("public institution");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[2]/div[1]/input[1]")).sendKeys("programer");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[3]/div[1]/input[1]")).sendKeys("new module");
Thread.sleep(2000);
WebElement ddown24 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[4]/div[1]/select[1]"));
Select select24 = new Select(ddown24);
select24.selectByValue("number:285");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[5]/div[1]/input[1]")).sendKeys("80");
Thread.sleep(2000);
WebElement ddown25 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[6]/div[1]/select[1]"));
Select select25 = new Select(ddown25);
select25.selectByValue("N");
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[1]/ng-form[1]/div[1]/div[3]/div[7]/div[1]/button[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[4]/div[3]/div[3]/button[2]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/input[1]")).click();
Thread.sleep(2000);


////for search the middle of the enquire 
////Add search
//Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/input[1]")).sendKeys("1614727");
////Search button
//Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[4]/button[2]")).click();
//Thread.sleep(10000);
////Edit
//Driver.findElement(By.xpath("//tbody/tr[1]/td[12]/div[1]/a[1]/i[1]")).click();
////Driver.findElement(By.xpath("")).click();
//Thread.sleep(2000);
////press another screen
//Driver.findElement(By.xpath("//tbody/tr[1]/td[12]/div[1]/div[1]/a[4]")).click();
//Thread.sleep(2000);


//save&next
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[1]/ul[1]/li[5]/span[1]")).click();
Thread.sleep(2000);
//Calendar
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/input[1]")).click();
Thread.sleep(2000);
//Today button
Driver.findElement(By.xpath("//button[contains(text(),'Today')]")).click();
Thread.sleep(2000);
//country
WebElement ddown26 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[2]/div[1]/select[1]"));
Select select26 = new Select(ddown26);
select26.selectByValue("number:33");
Thread.sleep(2000);
//province
WebElement ddown27 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[3]/div[1]/select[1]"));
Select select27 = new Select(ddown27);
select27.selectByValue("number:2");
Thread.sleep(2000);
//Nationality
WebElement ddown28 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[4]/div[1]/select[1]"));
Select select28 = new Select(ddown28);
select28.selectByValue("number:57");
Thread.sleep(2000);
//Race
WebElement ddown29 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[3]/ng-form[1]/div[1]/div[6]/div[1]/select[1]"));
Select select29 = new Select(ddown29);
select29.selectByValue("number:13502");
Thread.sleep(2000);
//Calendar
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[1]/div[1]/div[1]/input[1]")).click();
Thread.sleep(2000);
Driver.findElement(By.xpath("//button[contains(text(),'Today')]")).click();
Thread.sleep(2000);
//Payment of fee
WebElement ddown30 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[2]/div[1]/select[1]"));
Select select30 = new Select(ddown30);
select30.selectByValue("number:359");
Thread.sleep(2000);
//Payment plan 
WebElement ddown31 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[3]/div[1]/select[1]"));
Select select31 = new Select(ddown31);
select31.selectByValue("number:1");
Thread.sleep(2000);
//Payment Method
WebElement ddown32 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[4]/div[1]/select[1]"));
Select select32 = new Select(ddown32);
select32.selectByValue("number:1");
Thread.sleep(2000);
//Preferred day of payment
WebElement ddown33 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[1]/div[7]/ng-form[1]/div[1]/div[5]/div[1]/select[1]"));
Select select33 = new Select(ddown33);
select33.selectByValue("number:5290");
Thread.sleep(2000);
////Save&next
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[5]/form[1]/div[2]/button[2]")).click();
Thread.sleep(2000);
//Document Type Curriculum vitae
WebElement ddown34 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[1]/div[1]/select[1]"));
Select select34 = new Select(ddown34);
select34.selectByValue("number:5300");
Thread.sleep(8000);
//Upload 
Driver.findElement(By.xpath("//input[@id='FlagUploadBrowse']")).sendKeys("C:\\Users\\fm194\\Desktop\\Sample.pdf");
Thread.sleep(8000);
//Add
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[4]/div[1]/button[1]")).click();
Thread.sleep(8000);
//Document Type ID
WebElement ddown35 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[1]/div[1]/select[1]"));
Select select35 = new Select(ddown35);
select35.selectByValue("number:5301");
Thread.sleep(8000);
//Upload 
Driver.findElement(By.xpath("//input[@id='FlagUploadBrowse']")).sendKeys("C:\\Users\\fm194\\Desktop\\Sample.pdf");
Thread.sleep(8000);
//Add
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[4]/div[1]/button[1]")).click();
Thread.sleep(8000);
//Document Type Program
WebElement ddown36 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[1]/div[1]/select[1]"));
Select select36 = new Select(ddown36);
select36.selectByValue("number:21460");
Thread.sleep(8000);
//Upload 
Driver.findElement(By.xpath("//input[@id='FlagUploadBrowse']")).sendKeys("C:\\Users\\fm194\\Desktop\\Sample.pdf");
Thread.sleep(8000);
//Add
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[3]/div[1]/div[4]/div[1]/button[1]")).click();
Thread.sleep(2000);
//check box
Driver.findElement(By.xpath("//tbody/tr[1]/td[6]/div[1]/label[1]/input[1]")).click();
Thread.sleep(2000);
//check box
Driver.findElement(By.xpath("//tbody/tr[2]/td[6]/div[1]/label[1]/input[1]")).click();
Thread.sleep(2000);
//check box
Driver.findElement(By.xpath("//tbody/tr[3]/td[6]/div[1]/label[1]/input[1]")).click();
Thread.sleep(2000);
//Save & next
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[6]/form[1]/div[1]/div[6]/button[2]")).click();
Thread.sleep(2000);
//Race
WebElement ddown37 = Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/ng-form[1]/div[1]/div[1]/div[1]/select[1]"));
Select select37 = new Select(ddown37);
select37.selectByValue("number:5310");
Thread.sleep(2000);
//Upload
Driver.findElement(By.xpath("//input[@id='PopUploadBrowse']")).sendKeys("C:\\Users\\fm194\\Desktop\\Sample.pdf");
Thread.sleep(2000);
//Add
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/ng-form[1]/div[1]/div[4]/div[1]/button[1]")).click();
Thread.sleep(2000);	
//press ok
Driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
Thread.sleep(2000);	
//check box
Driver.findElement(By.xpath("//body[1]/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[6]/div[1]/label[1]/input[1]")).click();
//verify
Driver.findElement(By.xpath("//body/div[2]/div[1]/div[2]/div[2]/div[1]/div[3]/div[1]/div[3]/div[1]/div[1]/div[2]/ng-form[1]/div[7]/div[1]/div[11]/div[4]/div[2]/a[1]/i[1]")).click();
Thread.sleep(2000);	
//send to selection community
Driver.findElement(By.xpath("//button[contains(text(),'Send to Selection Committee')]")).click();

	}
	}
