package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

    public class ExtentManager {

        private static ExtentReports extent;

        public static ExtentReports getInstance() {

            if (extent == null) {

                ExtentSparkReporter sparkReporter =
                        new ExtentSparkReporter("test-output/ExtentReport.html");

                sparkReporter.config().setDocumentTitle("Automation Test Report");
                sparkReporter.config().setReportName("Selenium Test Execution Report");

                extent = new ExtentReports();
                extent.attachReporter(sparkReporter);

                extent.setSystemInfo("Tester", "Khaled");
                extent.setSystemInfo("Framework", "Selenium + Java + TestNG");
                extent.setSystemInfo("Environment", "QA");

            }

            return extent;
        }
    }


