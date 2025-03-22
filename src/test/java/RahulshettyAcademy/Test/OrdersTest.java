package RahulshettyAcademy.Test;

import org.testng.annotations.DataProvider;

import org.testng.annotations.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;


import RahulshettyAcademy.PageObject.CheckoutPage;
import RahulshettyAcademy.PageObject.ConfirmationPage;
import RahulshettyAcademy.PageObject.KartPage;
import RahulshettyAcademy.PageObject.OrderPage;
import RahulshettyAcademy.PageObject.ProductCatalogue;
import RahulshettyAcademy.TestComponents.BaseTest;

public class OrdersTest extends BaseTest{

	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
	{
		//String productName="ZARA COAT 3";
		
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("userName"),input.get("password"));
		
		List<WebElement> listOfProducts=productCatalogue.getProductList();
		
		productCatalogue.addProductToCart(input.get("productName"));
		
		KartPage kartpage=productCatalogue.goToCartPage();
		
		Boolean match=kartpage.veirfyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		
		CheckoutPage checkoutPage=kartpage.goToCheckout();
		checkoutPage.selectCountry("India");
		
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		String confirmationMsg=confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmationMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));		

	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void searchOrder() {
		
		String productName="ZARA COAT 3";
		
		ProductCatalogue productCatalogue=landingPage.loginApplication("anshika@gmail.com","Iamking@000");
		
		OrderPage orderPage=productCatalogue.goToOrderPage();
		
		Boolean match=orderPage.serchProductInOrders(productName);
		
		Assert.assertTrue(match);
	}	
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data=getJsonDatatoMap(System.getProperty("user.dir")+
				"//src//test//java//RhulshettyAcademy//data/purchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	
	/*Parameterization Using HashMap
	 
	@DataProvider
	public Object[][] getData()
	{
	
		HashMap<String,String> map=new HashMap<String,String>();
		map.put("userName", "anshika@gmail.com");
		map.put("password", "Iamking@000");
		map.put("productName", "ZARA COAT 3");
		
		HashMap<String,String> map1=new HashMap<String,String>();
		map1.put("userName", "shetty@gmail.com");
		map1.put("password", "Iamking@000");
		map1.put("productName", "IPHONE 13 PRO");

		return new Object[][] {{map},{map1}};

		
		
	}*/
	
	/*
	@DataProvider
	public Object[][] getData()
	{
		return new Object[][] {{"anshika@gmail.com","Iamking@000","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","IPHONE 13 PRO"}};
	}*/
}
