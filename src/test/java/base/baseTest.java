package base;
import config.configReader;
import drivers.DriverFactory;
import drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Log;

import java.net.MalformedURLException;
import java.time.Duration;

public class baseTest {
    public static WebDriver driver;


    @BeforeMethod
    public  void setup() throws MalformedURLException {
        Log.info("======== TEST STARTED");
        String url=configReader.getProperty("url");
        DriverFactory.createDriver();
        Log.info("Browser initialized successfully");
        driver=DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());

    }


    @AfterMethod
    public void tearDown(){
        Log.info("CLosing browser");
        DriverManager.quitDriver();
        Log.info("Browser closed successfully");
        driver=null;
        Log.info("===== TEST FINISHED =======");
    }



}
