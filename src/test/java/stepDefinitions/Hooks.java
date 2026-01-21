package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;
import utils.ScenarioContext;

public class Hooks {

   @Before
    public void setup() {
       ScenarioContext.clear();
   }

   @After
    public void tearDown(){
       DriverFactory.quitDriver();
   }

}
