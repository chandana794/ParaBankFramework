package Util;
import java.lang.reflect.Field;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;


//here in this listners class you simply call ExtentManager.getInstance() to start logging. This ensures your report 
//starts exactly once and flushes correctly at the end.
public class TestListener implements ITestListener {
	// 1. Make the ExtentReports object static so all tests use the same engine
    private static ExtentReports extent = ExtentManager.getInstance();
    
    // 2. Use ThreadLocal to ensure that in Data-Driven testing, 
    // each row has its own 'test' object. This prevents NullPointerExceptions.
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        // Create the test and save it in the ThreadLocal variable
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);
        System.out.println("Started Test: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	 WebDriver driver = null;

    	    try {
    	        Field f = result.getInstance()
    	                        .getClass()
    	                        .getSuperclass()
    	                        .getDeclaredField("driver");
    	        f.setAccessible(true);
    	        driver = (WebDriver) f.get(result.getInstance());
    	    } catch (Exception e) {
    	        System.out.println("Listener could not capture success driver: " + e.getMessage());
    	    }

    	    if (driver != null) {
    	        try {
    	            String screenshotPath = Screenshot.screenShot(driver, result.getName());

    	            if (extentTest.get() != null) {
    	                extentTest.get().pass(
    	                    "Test Passed - Evidence captured",
    	                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build()
    	                );
    	            }
    	        } catch (Exception e) {
    	            System.out.println("Screenshot skipped: " + e.getMessage());
    	        } finally {
    	            try {
    	                driver.quit();   // ✅ NOT close()
    	            } catch (Exception ignored) {}
    	        }
    	    }

    	    if (extentTest.get() != null) {
    	        extentTest.get().log(Status.PASS, "Test Executed Successfully");
    	    }

    	    updateExcelStatus(result, "PASS");
    }
    @Override
    public void onTestFailure(ITestResult result) {
    	WebDriver driver = null;

        try {
            // 1. Get the driver field from the Superclass (BaseClass)
            java.lang.reflect.Field f =
                    result.getInstance()
                          .getClass()
                          .getSuperclass()
                          .getDeclaredField("driver");

            // 2. Force access (driver is protected)
            f.setAccessible(true);

            // 3. Fetch the actual driver instance
            driver = (WebDriver) f.get(result.getInstance());

        } catch (Exception e) {
            System.out.println("Listener failed to grab the protected driver: " + e.getMessage());
        }

        if (driver != null) {
            try {
                // 4. Take screenshot BEFORE closing driver
                String screenshotPath = Screenshot.screenShot(driver, result.getName());

                // 5. Attach screenshot & failure details to report
                if (extentTest.get() != null) {
                    extentTest.get().fail(
                        "Test Failed - Screenshot attached",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build()
                    );
                    extentTest.get().log(Status.FAIL, "Fault details: " + result.getThrowable());
                }

            } catch (Exception e) {
                System.out.println("Screenshot skipped: " + e.getMessage());
            } finally {
                try {
                    driver.quit();   // ✅ ALWAYS quit, never close
                } catch (Exception ignored) {}
            }
        }

        // 6. Update Excel after handling browser
        updateExcelStatus(result, "FAIL");
    
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
    }

    // Helper method to keep the code clean
    private void updateExcelStatus(ITestResult result, String status) {
        try {
            Object[] params = result.getParameters();
            if (params != null && params.length > 0) {
                int row = (Integer) params[0];
                DataRead.Excelwrite(row, 5, status);
            }
        } catch (Exception e) {
            System.err.println("Failed to write to Excel: " + e.getMessage());
        }
    }
}
	


