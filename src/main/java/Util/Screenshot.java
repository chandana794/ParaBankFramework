package Util;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
	
	public static String screenShot(WebDriver driver, String testName)
	{
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String screenshotName = testName + "_" + timestamp + ".png";
        
        // Define the path where the screenshot will be saved
        String path = System.getProperty("user.dir") + "/reports/screenshots/" + screenshotName;
        
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(path);
            FileUtils.copyFile(source, destination);
            System.out.println("Screenshot captured: " + path);
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
        
        return "screenshots/" + screenshotName; // Return the path so Extent Report can find the image
    }
		
		
	}


