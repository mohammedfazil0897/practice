package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class loginpage extends BasePage {
    public loginpage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}



//    private By flashMessage = By.id("flash");

    // Constructor
    @FindBy(xpath=("//input[@id='userId']"))
	private WebElement usernameField;
 
	@FindBy(xpath=("//input[@id='Pwd']"))
	private WebElement passwordField;
 
	@FindBy(xpath=("//button[@id='LoginBtn']"))
	private WebElement loginButton;
   
//   WebElement usernameField = driver.findElement(By.xpath("//input[@id='userId']"));
//   WebElement passwordField = driver.findElement(By.xpath("//input[@id='Pwd']"));
//   WebElement loginButton = driver.findElement(By.xpath("//button[@id='LoginBtn']"));
   
    // Actions
    public void login(String username, String password) throws InterruptedException {
    	if (usernameField.isDisplayed()) {  // ❌ throws NullPointerException
    	    // do something
    		Type(usernameField, username);
    	}
    	if (passwordField.isDisplayed()) {
        Type(passwordField, password);
    	}
        click(loginButton);
        Reporter.log("Loggged in Successfully", true);
        
    }

//    public String getFlashMessage() {
//        return driver.findElement(flashMessage).getText();
//    }
}
