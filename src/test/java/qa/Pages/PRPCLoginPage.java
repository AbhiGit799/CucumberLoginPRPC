package qa.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PRPCLoginPage {

    WebDriver driver;
    ChromeOptions chromeOptions;

    public PRPCLoginPage(WebDriver driver, ChromeOptions chromeOptions) {
        this.driver = driver;
        this.chromeOptions = chromeOptions;
    }

    By usernameField = By.id("txtUserID");
    By passwordField = By.id("txtPassword");
    By loginButton = By.xpath("//*[@id=\"sub\"]");
    By OperatorButton = By.xpath("//*[@id=\"RULE_KEY\"]/div[2]/div/button");
    By LogOffButton = By.xpath("//*[@id=\"pyNavigation1664608156991\"]/li[8]/a/span[2]/span");

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password)
    {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton()
    {
       driver.findElement(loginButton).click();
    }

    public void clickOperatorButton(){driver.findElement(OperatorButton).click();}

    public void clickLogOffButton(){driver.findElement(LogOffButton).click();}


}
