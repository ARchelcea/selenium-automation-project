package base;

import java.time.Duration;

import org.json.JSONObject;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import testdata.URL;
import utils.Reader;
import pages.LoginPage;

public class BaseTest {

	protected static WebDriver driver;
    protected static LoginPage loginPage;

    @BeforeClass
    public static void beforeAll() {
        ChromeOptions chromeOptions = new ChromeOptions();

        chromeOptions.addArguments("--remote-allow-origins=*","ignore-certificate-errors");
        chromeOptions.addArguments("disable-infobars");
        chromeOptions.addArguments("disable-popup-blocking");
        chromeOptions.addArguments("disable-default-apps");
        chromeOptions.addArguments("no-first-run");
        chromeOptions.addArguments("no-default-browser-check");
        chromeOptions.addArguments("--disable-search-engine-choice-screen");
        chromeOptions.addArguments("start-maximized");
        chromeOptions.addArguments("disable-notifications");
        chromeOptions.addArguments("disable-extensions");
        chromeOptions.addArguments("guest");

        System.setProperty("webdriver.chrome.driver", 
        		   "C:\\Users\\robert.chelcea\\OneDrive - eggs unimedia GmbH\\Desktop\\chromedriv\\chromedriver-win64\\chromedriver.exe");
        
        driver = new ChromeDriver(chromeOptions);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginPage = new LoginPage(driver);
    }

    @Before
    public void before() {
        driver.get(URL.MAIN);
        Assert.assertEquals("Swag Labs", loginPage.getHeaderText());
    }

    @AfterClass
    public static void afterAll() {
        driver.close();
        driver.quit();
    }
    
    public void loginAndDismissAlert() {   // metoda pentru login si alerta
    	JSONObject user = Reader.getCredentials("valid_user");
    	String username = user.getString("username");
    	String password = user.getString("password");

    	// Login
    	loginPage.login(username, password);

    	// Asteapta si inchide alerta
    	try {
    	    driver.switchTo().alert().accept(); 
    	} catch (Exception e) {
    	    System.out.println("No alert appeared.");
    	}
    }
}
