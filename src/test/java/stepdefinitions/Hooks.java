package stepdefinitions;

import io.cucumber.java.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import base.BaseTest;
import utils.ConfigReader;

public class Hooks {

    @Before
    public void setup() {

        String browser = ConfigReader.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            BaseTest.driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            BaseTest.driver = new FirefoxDriver();
        }

        BaseTest.driver.manage().window().maximize();
        BaseTest.driver.get(ConfigReader.getProperty("url"));
    }

    @After
    public void tearDown() {
        BaseTest.driver.quit();
    }
}