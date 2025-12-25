package qa.stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import qa.Pages.PRPCLoginPage;

import java.time.LocalDateTime;

public class LoginPRPCSteps {

    public static WebDriver driver;
    public static ChromeOptions chromeOptions;
    public static DesiredCapabilities capabilities;
    PRPCLoginPage prpcLoginPage;

    @Given("Operator is on the login page")
    public void operatorIsOnTheLoginPage() {

        try {
            System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
            capabilities = new DesiredCapabilities();
            chromeOptions = new ChromeOptions();
            capabilities.setCapability("build","Handle Auth");
            chromeOptions.addArguments(new String[]{"--remote-allow-origins=*"});
            chromeOptions.addArguments(new String[]{"--incognito"});
            driver = new ChromeDriver(chromeOptions);
            driver.manage().window().maximize();
            driver.get("http://localhost:8080/prweb/PRServlet/app/default/");

            //Sending Driver
            prpcLoginPage = new PRPCLoginPage(driver,chromeOptions);

        }
        catch (Exception e)
        {
            System.out.println(e.toString());
        }
    }

    @When("Operator enter {string} and {string}")
    public void operatorEnterAnd(String arg0, String arg1) {
        prpcLoginPage.enterUsername(arg0);
        prpcLoginPage.enterPassword(arg1);
    }

    @And("Click on login button")
    public void clickOnLoginButton() {
        try {
            prpcLoginPage.clickLoginButton();
            Thread.sleep(5000);
        }
        catch (Exception e)
        {
            System.out.println(e.toString());
        }
    }

    @Then("Operator {string} should logged in successfully")
    public void operatorShouldLoggedInSuccessfully(String arg0) {
        
    }

    @When("Operator click on logoff button")
    public void operatorClickOnLogoffButton() throws InterruptedException {
        prpcLoginPage.clickOperatorButton();
        Thread.sleep(5000);
    }

    @Then("Operator should be logged out")
    public void operatorShouldBeLoggedOut() throws InterruptedException {
        prpcLoginPage.clickLogOffButton();
        Thread.sleep(5000);
    }

    @AfterStep
    public void Capture (Scenario scenario) {

           if(driver!=null)
           {
               byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs (OutputType. BYTES);
               scenario.attach(screenshot, "image/png", "Step Screenshot");
               LocalDateTime currentDateTime =  LocalDateTime.now();
               scenario.attach(String.valueOf(currentDateTime), "text/plain", "Execution DateTime");
               String AppURL = driver.getCurrentUrl();
               //For attaching in cucumber report
               scenario.attach(AppURL.getBytes(), "text/plain", "Application URL");
           }


    }





    @And("Operator should close the browser")
    public void operatorShouldCloseTheBrowser() {

    }

    @After
    public void closedriver()
    {
        driver.close();
    }
}
