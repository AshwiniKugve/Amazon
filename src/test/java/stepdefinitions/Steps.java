package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.HomePage;
import utils.ConfigReader;
import base.BaseTest;

public class Steps {

    WebDriver driver = BaseTest.driver;
    HomePage homePage;

    //given
    @Given("user opens amazon website")
    public void user_opens_amazon_website() {
        homePage = new HomePage(driver);
        driver.get(ConfigReader.getUrl());
    }

    @When("user searches for {string}")
    public void user_searches_for(String product) {
        homePage.searchProduct(product);
    }

    @Then("search results should be displayed")
    public void search_results_should_be_displayed() {
        Assert.assertTrue(homePage.isResultsDisplayed(), "Results not displayed!");
    }
}