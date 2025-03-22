package RahulshettyAcademy.PageObject;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulshettyAcademy.AbstractComponents.AbstractComponent;

public class KartPage extends AbstractComponent{
	WebDriver driver;

	public KartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;
	
	@FindBy(css=".cartSection h3")
	private List<WebElement> productTitles;
	
	@FindBy(css=".fa.fa-shopping-cart")
	WebElement kart;
	
	@FindBy(css=".cartWrap")
	List<WebElement> productsInKart;
	
	public Boolean veifyProductDisplay(String productName) 
	{
		Boolean match=productTitles.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	
	public void checkIteminKart(String item) 
	{
		
		kart.click();
		for(WebElement product:productsInKart)
		{
			if(product.getText().contains(item))
			{
				System.out.println("Item added successfully");
			}
		}

		
	}


	public Boolean veirfyProductDisplay(String productName) {
		Boolean match=productTitles.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		return match;
	}


	public CheckoutPage goToCheckout() {
		checkoutEle.click();
		return new CheckoutPage(driver);
	}
	

}
