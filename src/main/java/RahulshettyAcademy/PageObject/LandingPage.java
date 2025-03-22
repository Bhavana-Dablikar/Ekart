package RahulshettyAcademy.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAcademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	WebDriver driver;
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userName;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(xpath="//input[@id='login']")
	WebElement click;
	
	@FindBy(css=".toast-message")
	WebElement errorMsg;
	
	public ProductCatalogue loginApplication(String username, String pass)
	{
		userName.sendKeys(username);
		password.sendKeys(pass);
		click.click();
		return new ProductCatalogue(driver);
	}
	
	public  String getErrorMessage()
	{
		waitForElementToAppear(errorMsg);
		String errorMessage=errorMsg.getText();
		
		return errorMessage;
		
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}

}
