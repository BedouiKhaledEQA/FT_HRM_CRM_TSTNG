package data_provider;

import org.testng.annotations.DataProvider;

public class myDataProvider {
    @DataProvider(name = "loginData")
    public Object[][]getData(){
        return new Object[][]{
                {"F1","F1",false},
                {"F2","F2",false},
                {"Admin","admin123",true},
        };
    }
}
