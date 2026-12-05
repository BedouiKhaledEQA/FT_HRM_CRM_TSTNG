package drivers;

import org.openqa.selenium.WebDriver;
import config.configReader;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {
    public static WebDriver driver;

    public static WebDriver createDriver() throws MalformedURLException {

        String hubUrl=configReader.getProperty("hubUrl");
        String br=configReader.getProperty("browser");
        String executionEnv=configReader.getProperty("exec_env");

        if(executionEnv.equalsIgnoreCase("remote")){
            DesiredCapabilities des =new DesiredCapabilities();
            switch (br.toLowerCase()){
                case "chrome":
                case "firefox":
                case "edge":
                    des.setBrowserName(br.toLowerCase());
                    break;
                default:
                    throw new IllegalArgumentException("INVALID BROWSER"+br);
            }
            return new RemoteWebDriver(new URL(hubUrl),des);
        }else {
            switch (br.toLowerCase()){
                case "chrome":
                    driver=new ChromeDriver();
                    break;
                case "firefox":
                    driver=new FirefoxDriver();
                    break;
                case "edge":
                    driver=new EdgeDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid Browser"+br);
            }
        }
        DriverManager.setDriver(driver);
        return driver;

    }
}
