package RahulshettyAcademy.PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAcademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	WebDriver driver;

	public CheckoutPage(WebDriver driver) 
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="//button[contains(@class,'ta-item')][2]")
	WebElement selectCountry;
	
	By ele=new By.ByCssSelector(".ta-reasults");
	
	public void selectCountry(String countryName) throws InterruptedException
	{
		Actions a =new Actions(driver);
		a.sendKeys(country,"India").build().perform();
	//	waitForElementToAppear(By.cssSelector(".ta-reasults"));
		selectCountry.click();
	//	Thread.sleep(1000);
		
	}
	public ConfirmationPage submitOrder()
	{
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript("arguments[0].click();",submit);

		return new ConfirmationPage(driver);
	}

}
