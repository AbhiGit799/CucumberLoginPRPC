import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

public class TestSelChromeDrivers {

    public static WebDriver driver;
    public static ChromeOptions chromeOptions;
    public static DesiredCapabilities capabilities;

    public static void main(String[] args) {

        //---------------------Opening Chrome in Normal Window---------------------

        // Set the path to the ChromeDriver executable
//        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
//        // Create a new instance of the Chrome driver
//        WebDriver driver = new ChromeDriver();
//        // Open a website
//        driver.get("https://www.google.com");
//        // Optional: Maximize the browser window
//        driver.manage().window().maximize();

        //-----------------------------------------------------------------------

        //--------------Opening Chrome in incognito mode--------------------------

        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        capabilities = new DesiredCapabilities();
        chromeOptions = new ChromeOptions();
        capabilities.setCapability("build","Handle Auth");
        chromeOptions.addArguments(new String[]{"--remote-allow-origins=*"});
        chromeOptions.addArguments(new String[]{"--incognito"});
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        // driver.get("https://www.facebook.com");
        // http://localhost:8080/prweb/PRServlet/app/default/

        //
        driver.get("http://localhost:8080/prweb/PRServlet/app/default/");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.quit();

        //--------------------------------------------------------------------------

    }
}
