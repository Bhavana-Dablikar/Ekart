package RahulshettyAcademy.Test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import RahulshettyAcademy.PageObject.ProductCatalogue;
import RahulshettyAcademy.TestComponents.BaseTest;

public class ErrorValidationTest extends BaseTest
{
	@Test
	public void invalidUserName()
	{
		
		ProductCatalogue productCatalogue=landingPage.loginApplication("bhavana@gmail.com","Iamking@000");
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
		
	}
	@Test(groups= {"ErrorHandling"})
	public void invalidPassword()
	{
		
		ProductCatalogue productCatalogue=landingPage.loginApplication("anshika@gmail.com","Iamking@");
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
		
	}
	

}
