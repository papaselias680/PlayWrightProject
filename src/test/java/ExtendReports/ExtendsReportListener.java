package ExtendReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;


public class ExtendsReportListener  implements ITestListener {

    public static ExtentReports extentReports = ExtentReportManager.extentSetup();
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();


    @Override
    public void onTestStart(TestResult result) {
        // Create a new test in the extent report for each test method
        // and associate it with the current thread
        ExtentTest test = extentReports.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // Log the success of the test
        extentTest.get().pass("Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // Log the failure of the test
        extentTest.get().fail("Test failed: " + result.getMethod().getMethodName() + " - " + result.getThrowable());

    }
    @Override
    public void onTestSkipped(ITestResult result) {
        // Log the skipped test
        extentTest.get().skip("Test skipped: " + result.getMethod().getMethodName());
    }

    public void onFinish(ITestContext context) {
        // Flush the extent reports at the end of the test run
        extentReports.flush();
    }

    @Override
    public void onStart(ITestContext context) {
        // Initialize the extent reports at the start of the test run
        extentReports = ExtentReportManager.extentSetup();
    }


}
