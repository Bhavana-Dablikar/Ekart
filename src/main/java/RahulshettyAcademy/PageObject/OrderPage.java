package RahulshettyAcademy.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAcademy.AbstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{
	
	WebDriver driver;

	public OrderPage(WebDriver driver) 
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//tbody/tr/td[2]")
	List<WebElement> orders;
	
	public Boolean serchProductInOrders(String productName)
	{
		Boolean match=orders.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		return match;
	}

}
