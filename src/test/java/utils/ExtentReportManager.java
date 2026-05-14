package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.*;

public class ExtentReportManager implements ITestListener, ISuiteListener {

    static ExtentReports extent;
    static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // ── Suite start — create report ──────────────────────────────────────────
    @Override
    public void onStart(ISuite suite) {
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/TestReport.html");
        spark.config().setDocumentTitle("MakeMyTrip Test Report");
        spark.config().setReportName("Automation Results — Sprint 1, 2, 3");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Application", "MakeMyTrip");
        extent.setSystemInfo("Browser",     "Chrome");
        extent.setSystemInfo("Environment", "Production");
        extent.setSystemInfo("Tester",      "Automation Team");
    }

    // ── Each test starts ─────────────────────────────────────────────────────
    @Override
    public void onTestStart(ITestResult result) {
        String className  = result.getTestClass().getName();
        String methodName = result.getMethod().getMethodName();

        // Label based on sprint
        String sprintLabel;
        if (className.contains("CabBooking")) {
            sprintLabel = "Sprint 1 — Cab Booking";
        } else if (className.contains("GiftCard")) {
            sprintLabel = "Sprint 2 — Gift Card";
        } else if (className.contains("Hotel")) {
            sprintLabel = "Sprint 3 — Hotel Booking";
        } else {
            sprintLabel = methodName;
        }

        ExtentTest extentTest = extent.createTest(
                sprintLabel + " | " + methodName);
        extentTest.info("Class  : " + className);
        extentTest.info("Method : " + methodName);
        test.set(extentTest);
    }

    // ── Test passed ──────────────────────────────────────────────────────────
    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("✔ Test Passed — " +
                result.getMethod().getMethodName());
    }

    // ── Test failed ──────────────────────────────────────────────────────────
    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail("✖ Test Failed — " +
                result.getMethod().getMethodName() +
                "\nReason: " + result.getThrowable().getMessage());
    }

    // ── Test skipped ─────────────────────────────────────────────────────────
    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("⚠ Test Skipped — " +
                result.getMethod().getMethodName());
    }

    // ── Suite finish — flush report ──────────────────────────────────────────
    @Override
    public void onFinish(ISuite suite) {
        extent.flush();
        System.out.println("✔ Report generated: reports/TestReport.html");
    }

    // ── Get current test instance ────────────────────────────────────────────
    public static ExtentTest getTest() {
        return test.get();
    }
}