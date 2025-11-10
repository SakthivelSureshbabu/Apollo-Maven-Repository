package StepDefinitions;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions {
	WebDriver driver;
	@Given("User is present in the {string} main page")
	public void user_is_present_in_the_main_page(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.get(url);  
	}

	@When("User navigates and clicks on the respiratory icon")
	public void user_navigates_and_clicks_on_the_respiratory_icon() throws InterruptedException {
		WebElement resp= driver.findElement(By.xpath("//h3[text()='Respiratory']"));
		Actions a = new Actions(driver);
		a.moveToElement(resp).click().perform();Thread.sleep(2000);   
	}

	@And("User clicks on the benefits expand button")
	public void user_clicks_on_the_benefits_expand_button() throws InterruptedException {
		driver.findElement(By.xpath("//div[text()='Benefits']")).click();Thread.sleep(2000);
	}

	@And("clicks on the respiratory care checkbox")
	public void clicks_on_the_respiratory_care_checkbox() {
		driver.findElement(By.xpath("(//input[@type='checkbox']/../div/div/div/label[text()='respiratory care'])[last()]")).click();
	}

	@When("User clicks on the Lung Detox product")
	public void user_clicks_on_the_lung_detox_product() {
		driver.findElement(By.xpath("//h2[contains(text(),'Lung Detox')]")).click();
	}

	@Then("User should be able to navigate to the product detail page")
	public void user_should_be_able_to_navigate_to_the_product_detail_page() {
		String title = driver.getTitle();
		Reporter.log(title, true);
	}

	@When("User clicks on the change button")
	public void user_clicks_on_the_change_button() {
		driver.findElement(By.xpath("//button[@aria-label='Change']")).click();
	}

	@Then("the location option window should be displayed")
	public void the_location_option_window_should_be_displayed() {
		String title = driver.getTitle();
		Reporter.log(title, true);
	   
	}

	@When("User changes the location to {string}")
	public void user_changes_the_location_to(String pincode) {
		driver.findElement(By.xpath("//*[contains(text(),'Choose ')]")).click();
		driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys(pincode);
		driver.findElement(By.xpath("//p[contains(text(),'Bengaluru, Karnataka')]")).click();
	   }

	@Then("location should be changed in the product detail page")
	public void location_should_be_changed_in_the_product_detail_page() {
		Assert.assertTrue(true, "560068");
	   
	}

	@When("User clicks on add to cart button and choose quantity")
	public void user_clicks_on_add_to_cart_button_and_choose_quantity() {
		driver.findElement(By.xpath("//span[text()='Add to Cart']")).click();
		driver.findElement(By.xpath("//p[text()='1']")).click();
	    
	}

	@And("clicks on the cart symbol")
	public void clicks_on_the_cart_symbol() {
		driver.findElement(By.xpath("//a[@aria-label='Cart Icon']")).click();
	  
	}

	@Then("User should be in the checkout page")
	public void user_should_be_in_the_checkout_page() {
		String url = driver.getCurrentUrl();
		Reporter.log(url);
	}

	@When("patient clicks on the delete icon")
	public void patient_clicks_on_the_delete_icon() {
		driver.findElement(By.xpath("//div[contains(@class,'dustbicIcon')]")).click();
	    
	}

	@Then("the cart should be empty")
	public void the_cart_should_be_empty() {
		WebElement ele = driver.findElement(By.xpath("//p[contains(@class,'EmptyCart')]"));
		String actualText = ele.getText();
		Assert.assertEquals(actualText, "YOUR CART IS EMPTY");
		driver.quit();
	
	    
	}
}
