package TC;
import base.baseTest;
import data_provider.myDataProvider;
import listeners.myListeners;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.loginPage;

@Listeners(myListeners.class)
public class loginTest extends baseTest{


    @Test(dataProvider = "loginData",dataProviderClass = myDataProvider.class)
    public void verifyLogin(String username,String password,boolean expectedResult) {
        pages.loginPage login=new loginPage(driver);
        login.login(username,password);

        if (expectedResult) {
            System.out.println("EXECUTION DU IF - LOGIN SUCCESS");
            Assert.assertTrue(login.isDashboardMessageIsDisplayed());
        } else {
            System.out.println("EXECUTION DU ELSE - LOGIN FAILED");
            Assert.assertTrue(login.isMessageErrorIsDisplayed());
        }



    }




}
