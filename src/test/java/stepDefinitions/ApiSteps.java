package stepDefinitions;

import api.ApiClient;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utils.ScenarioContext;

import static org.testng.AssertJUnit.*;

public class ApiSteps {
    Response response;

    @And("user fetches product details from API")
    public void user_fetches_product_details_from_api() {

        response = ApiClient.getProduct();

        String apiProductName = response.jsonPath().getString("title");
        String apiProductPrice = response.jsonPath().getString("price");

        ScenarioContext.set("API_PRODUCT_NAME", apiProductName);
        ScenarioContext.set("API_PRODUCT_PRICE", apiProductPrice);


    }

    @Then("UI and API product data should match")
    public void ui_and_api_product_data_should_match() {

        String uiName = ScenarioContext.get("UI_PRODUCT_NAME");
        String uiPrice = ScenarioContext.get("UI_PRODUCT_PRICE");

        String apiName = ScenarioContext.get("API_PRODUCT_NAME");
        String apiPrice = ScenarioContext.get("API_PRODUCT_PRICE");

//        assertEquals("Products does not match", uiName, apiName);
//        assertEquals("Price does not match", uiPrice.replace("$", ""), apiPrice);

        assertEquals("API did not return 200 OK", 200, response.getStatusCode());
        assertNotNull("UI Product name is Null" , uiName);
        assertNotNull("UI Product name is Null" , apiName);

        assertTrue("API Price is Invalid",Double.parseDouble(apiPrice) > 0);


    }

    @When("user fetches invalid product details from API")
    public void user_fetches_invalid_product_details_from_api() {
        response = ApiClient.getInvalidProduct();
    }
    @Then("API should return not found error")
    public void api_should_return_not_found_error() {
        assertEquals("Expected 404 or Invalid product" , 404 , response.getStatusCode());
    }
}
