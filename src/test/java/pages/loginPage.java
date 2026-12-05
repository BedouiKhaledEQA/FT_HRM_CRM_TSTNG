package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class loginPage extends basePage{

    public loginPage(WebDriver driver){
        super(driver);
    }

    private final By username =By.name("username");
    private final By password =By.name("password");
    private final By loginButton =By.cssSelector("button[type='submit']");
    private final By errorMessage =By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']");
    private final By dashboardMessage =By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='Dashboard']");



    public void login(String user,String pass) {
        enterText(username,user);
        enterText(password,pass);
        click(loginButton);
    }


    public boolean isMessageErrorIsDisplayed(){
        return isDisplayed(errorMessage);
    }

    public boolean isDashboardMessageIsDisplayed(){
        return isDisplayed(dashboardMessage);
    }



}
