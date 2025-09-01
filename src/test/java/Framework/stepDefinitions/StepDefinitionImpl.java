package Framework.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Framework.PageObjects.CartPage;
import Framework.PageObjects.CheckoutPage;
import Framework.PageObjects.ConfirmationPage;
import Framework.PageObjects.LandingPage;
import Framework.PageObjects.ProductCatalog;
import Framework.TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {
	
	public LandingPage landingPage;
	ProductCatalog productsCatalog;
	ConfirmationPage confrimationPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage=launchApplication()	;//where driver is initialized, and URL is specified
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String userName, String password)
	{
		productsCatalog  = landingPage.loginApplication(userName,password);//where credentials are provided	
	}
	@When("^I add (.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products=productsCatalog.getProductsList();//using getProductList() to extract all the products and assign it to a variable
		productsCatalog.addProductToCart(productName);
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_sumbit_order(String productName) throws InterruptedException
	{
		CartPage cartPage = productsCatalog.goToCart();//navigate to cart page		
		Boolean match=cartPage.verifyProductsDisplay(productName);//Pass product into argument so to be utilized in class
		Assert.assertTrue(match);// checking whether the match boolean variable is returning true(Means it is acquiring Zaracoat3)
		System.out.println("added to cart");
		
		CheckoutPage checkoutPage=cartPage.goToCheckout();
		checkoutPage.selectCountry("india");//select country
		
		
		confrimationPage=checkoutPage.submit();		
	}
	
	@Then("{string} message is displayed on Confirmation Page")
	public void message_displayed_on_confirmationPage(String string) {
		String confirmmessage=confrimationPage.getConfirmationMessage();
		Assert.assertTrue(confirmmessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("{string} error message is displayed")
	public void error_message_is_displayed(String string) {
		Assert.assertEquals(string, landingPage.getErrorMessage());
		driver.close();
	}

}
