package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;
import utils.ScenarioContext;

import static org.testng.Assert.assertTrue;

public class UiSteps {

    WebDriver driver;

    @Given("user is on SauceDemo login page")
    public void user_is_on_sauce_demo_login_page() {
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @When("user logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @Then("user should see products page")
    public void user_should_see_products_page() {
        boolean isDisplayed = driver.findElement(By.xpath("//span[contains(text(),'Products')]")).isDisplayed();

        assertTrue(isDisplayed, "Products page not displayed");
    }

    @And("user captures first product details from UI")
    public void user_captures_first_product_details_from_ui() {

        String productName = driver.findElements(By.className("inventory_item_name"))
                .get(0).getText();
        String productPrice = driver.findElements(By.className("inventory_item_price"))
                .get(0).getText();

        ScenarioContext.set("UI_PRODUCT_NAME", productName);
        ScenarioContext.set("UI_PRODUCT_PRICE", productPrice);

    }
}
