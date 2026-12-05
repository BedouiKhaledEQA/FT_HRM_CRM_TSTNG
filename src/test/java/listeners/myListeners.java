
package listeners;

import base.baseTest;
import reporting.ExtentManager;
import reporting.ExtentTestManager;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class myListeners implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        String parameters = Arrays.toString(result.getParameters());

        ExtentTestManager.setTest(
                ExtentManager.getInstance().createTest(testName + " " + parameters)
        );

        ExtentTestManager.getTest().log(Status.INFO, "Test Started");

        System.out.println("TEST STARTED : " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");

        System.out.println("TEST PASSED : " + result.getName());

        ExtentTestManager.unload();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());

        System.out.println("TEST FAILED : " + result.getName());

        WebDriver driver = baseTest.driver;

        if (driver != null) {

            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    "screenshot/" + result.getName() + ".png"
            );

            try {
                FileUtils.copyFile(screenshot, destination);

                String base64Screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BASE64);

                ExtentTestManager.getTest().fail(
                        "Screenshot on failure",
                        MediaEntityBuilder.createScreenCaptureFromBase64String(
                                base64Screenshot
                        ).build()
                );

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        ExtentTestManager.unload();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");

        System.out.println("TEST SKIPPED : " + result.getName());

        ExtentTestManager.unload();
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {

        ExtentManager.getInstance().flush();

        System.out.println("EXTENT REPORT GENERATED SUCCESSFULLY");
    }
}
