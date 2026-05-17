package Util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
//this class is designed to be Thread-Safe (using the getInstance pattern) so that it doesn't try to create multiple report files 
//if you run tests in parallel.
public class ExtentManager {	
	    
	    private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	            extent = createInstance();
	        }
	        return extent;
	    }

	    private static ExtentReports createInstance() {
	        // Define report path: target/ExtentReport.html
	        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/ExtentReport.html");
	        
	        // Configuration
	        sparkReporter.config().setTheme(Theme.DARK);
	        sparkReporter.config().setDocumentTitle("ParaBank Automation Report");
	        sparkReporter.config().setReportName("Login Feature Regression");
	        sparkReporter.config().setEncoding("utf-8");
	        sparkReporter.config().setTimeStampFormat("MMM dd, yyyy HH:mm:ss");

	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);
	        
	        // System/Environment Info
	        extent.setSystemInfo("Automation Tester", "Vijay");
	        extent.setSystemInfo("Environment", "QA-Server-1");
	        extent.setSystemInfo("OS", System.getProperty("os.name"));
	        extent.setSystemInfo("Browser", "Chrome");

	        return extent;
	    }
	}


